package com.techie.microservices.inventory.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@ControllerAdvice
public class GlobalExceptionsHandler {


    @ExceptionHandler(value = ProductNotFound.class)
    @ResponseStatus(NOT_FOUND)
    @ResponseBody
    public ResponseEntity<ErrorResponse> handleProductNotFound(){
        ErrorResponse errorResponse = new ErrorResponse("Product Not Found");
        return new ResponseEntity<>(errorResponse, NOT_FOUND);
    }
}
