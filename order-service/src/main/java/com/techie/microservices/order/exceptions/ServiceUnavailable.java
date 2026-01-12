package com.techie.microservices.order.exceptions;

public class ServiceUnavailable extends RuntimeException{

    private final String message;
    public ServiceUnavailable(String message) {
        super(message);
        this.message = message;
    }


}
