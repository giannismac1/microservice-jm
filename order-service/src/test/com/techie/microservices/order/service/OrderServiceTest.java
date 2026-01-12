import com.techie.microservices.order.dto.InventoryResponse;
import com.techie.microservices.order.dto.OrderLinesItemDTO;
import com.techie.microservices.order.dto.OrderRequest;
import com.techie.microservices.order.exceptions.ProductNotFound;
import com.techie.microservices.order.repository.OrderRepository;
import com.techie.microservices.order.service.OrderService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClient.RequestHeadersSpec;
import org.springframework.web.reactive.function.client.WebClient.RequestHeadersUriSpec;
import org.springframework.web.reactive.function.client.WebClient.ResponseSpec;
import org.springframework.web.util.UriBuilder;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;
    @Mock
    private WebClient getWebClient;

    @SuppressWarnings("rawtypes")
    @Mock
    private RequestHeadersUriSpec uriSpecMock;

    @SuppressWarnings("rawtypes")
    @Mock
    private RequestHeadersSpec headersSpecMock;
    @InjectMocks
    private OrderService orderService;



    @Test
    public void testPlaceOrder() throws ProductNotFound {
        List<OrderLinesItemDTO> orderLinesItemDTO = new ArrayList<>();
        orderLinesItemDTO.add(new OrderLinesItemDTO(Long.parseLong("1"),null,"test", BigDecimal.valueOf(1),1));
        OrderRequest orderRequest = new OrderRequest(orderLinesItemDTO);

        InventoryResponse[] inventoryResponses = new InventoryResponse[1];

        InventoryResponse inventoryResponse = new InventoryResponse();
        inventoryResponse.setIsInStock(Boolean.TRUE);
        inventoryResponse.setSkuCode("test");
        inventoryResponses[0] = inventoryResponse;


        ResponseSpec responseSpecMock = Mockito.mock(ResponseSpec.class);

        when(getWebClient.get()).thenReturn(uriSpecMock);
        when(uriSpecMock.uri(eq("http://localhost:8082/api/inventory"),ArgumentMatchers.<Function<UriBuilder, URI>>any())).thenReturn(headersSpecMock);
        when(headersSpecMock.retrieve()).thenReturn(responseSpecMock);
        when(responseSpecMock.bodyToMono(InventoryResponse[].class))
                .thenReturn(Mono.just(inventoryResponses));

        orderService.placeOrder(orderRequest);

        verify(orderRepository, times(1)).save(any());
    }

}
