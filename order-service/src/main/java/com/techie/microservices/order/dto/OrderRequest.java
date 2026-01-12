package com.techie.microservices.order.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;


@Data
@AllArgsConstructor
public class OrderRequest{
    private List<OrderLinesItemDTO> orderLinesItemDTO;
}


