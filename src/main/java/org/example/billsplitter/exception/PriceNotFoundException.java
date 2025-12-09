package org.example.billsplitter.exception;

public class PriceNotFoundException extends RuntimeException {
    public PriceNotFoundException(String foodName) {
        super("Price not found for " + foodName);
    }
}
