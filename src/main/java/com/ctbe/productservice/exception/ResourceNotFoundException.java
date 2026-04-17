package com.ctbe.productservice.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(Long id) {
        super("Product " + id + " not found");
    }
}