package com.techie.microservices.order.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import static org.springframework.http.HttpStatus.NOT_FOUND;
import static org.springframework.http.HttpStatus.SERVICE_UNAVAILABLE;

@ControllerAdvice
public class GlobalExceptionsHandler {


    @ExceptionHandler(value = ProductNotFound.class)
    @ResponseStatus(NOT_FOUND)
    @ResponseBody
    public ResponseEntity<ErrorResponse> handleProductNotFound(ProductNotFound productNotFound){
        ErrorResponse errorResponse = new ErrorResponse(productNotFound.getMessage());
        return new ResponseEntity<>(errorResponse, NOT_FOUND);
    }

    @ExceptionHandler(value = ServiceUnavailable.class)
    @ResponseStatus(SERVICE_UNAVAILABLE)
    @ResponseBody
    public ResponseEntity<ErrorResponse> handleProductNotFound1(ServiceUnavailable productNotFound){
        ErrorResponse errorResponse = new ErrorResponse(productNotFound.getMessage());
        return new ResponseEntity<>(errorResponse, SERVICE_UNAVAILABLE);
    }
}
