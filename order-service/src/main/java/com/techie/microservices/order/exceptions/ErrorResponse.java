package com.techie.microservices.order.exceptions;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public final class ErrorResponse {
    private String message;
}
