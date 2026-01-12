package com.techie.microservices.inventory.exceptions;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class ProductNotFound extends RuntimeException {

    private final String message;
    public ProductNotFound(String message) {
        super(message);
        this.message = message;
    }


}
