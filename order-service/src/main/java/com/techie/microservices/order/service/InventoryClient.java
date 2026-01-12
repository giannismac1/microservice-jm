package com.techie.microservices.order.service;

import com.techie.microservices.order.dto.InventoryResponse;
import com.techie.microservices.order.exceptions.ServiceUnavailable;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class InventoryClient {
    private  final WebClient.Builder getWebClient;
    @CircuitBreaker(name = "inventory", fallbackMethod = "fallback")
    public InventoryResponse[] fetch(Set skuCodes) {return getWebClient.build().get()
            .uri("http://inventory-service/api/inventory",
                    uriBuilder -> uriBuilder.queryParam("skuCodes",skuCodes).build())
            .retrieve().bodyToMono(InventoryResponse[].class).block();
    }
    public InventoryResponse[] fallback(Set skuCodes, Throwable t) {
        throw new ServiceUnavailable("test");
    }
}