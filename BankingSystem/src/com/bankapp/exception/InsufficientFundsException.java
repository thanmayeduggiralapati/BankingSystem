package com.bankapp.exception;

public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException() {
        super("Insufficient funds or minimum balance requirement not met.");
    }
}
