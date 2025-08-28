package com.nahrok.inghubs_brokagefirmchallenge.exception;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(String message) {
        super(message);
    }
}