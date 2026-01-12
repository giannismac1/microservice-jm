package com.techie.microservices.order.service;


import com.techie.microservices.order.dto.InventoryResponse;
import com.techie.microservices.order.dto.OrderLinesItemDTO;
import com.techie.microservices.order.dto.OrderRequest;
import com.techie.microservices.order.exceptions.ProductNotFound;
import com.techie.microservices.order.model.Order;
import com.techie.microservices.order.model.OrderLineItems;
import com.techie.microservices.order.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private  final InventoryClient inventoryClient;
    private final String productNotFoundMessage = "Product/s Not Found with codes, ";

    public List<Order> getOrders(){
        return orderRepository.findAll();
    }
    @Transactional
    public void placeOrder(OrderRequest orderRequest)  {
        Order order = new Order();
        order.setOrderNumber(UUID.randomUUID().toString());

        List<OrderLineItems> items = orderRequest.getOrderLinesItemDTO()
                .stream()
                .map(this::mapToEntity)
                .toList();
        order.setOrderLineItemsList(items);

        Set<String> skuCodesOrdered = order.getOrderLineItemsList().stream().map(OrderLineItems -> OrderLineItems.getSkuCode()).collect(Collectors.toSet());

        InventoryResponse [] isInStock = inventoryClient.fetch(skuCodesOrdered);

        if (isInStock == null || isInStock.length == 0){
            throw new ProductNotFound(productNotFoundMessage);
        }

        Set<String> notAvaliableForOrder = skuCodesOrdered.stream()
                .filter(skuCode ->
                        Arrays.stream(isInStock)
                                .noneMatch(response -> response.getSkuCode().equals(skuCode) && response.getIsInStock())
                )
                .collect(Collectors.toSet());

        if (notAvaliableForOrder.size() > 0) {
            throw new ProductNotFound(productNotFoundMessage + String.join(",", notAvaliableForOrder));
        } else {
            orderRepository.save(order);
        }
    }

    private OrderLineItems mapToEntity(OrderLinesItemDTO orderLinesItemDTO) {
        OrderLineItems  orderLineItems = new OrderLineItems();
        orderLineItems.setPrice(orderLinesItemDTO.getPrice());
        orderLineItems.setQuantity(orderLinesItemDTO.getQuantity());
        orderLineItems.setSkuCode(orderLinesItemDTO.getSkuCode());
        return orderLineItems;

    }


}
