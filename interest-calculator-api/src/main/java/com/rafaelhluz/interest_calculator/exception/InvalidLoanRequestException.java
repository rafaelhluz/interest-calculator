package com.rafaelhluz.interest_calculator.exception;


public class InvalidLoanRequestException extends RuntimeException {
    public InvalidLoanRequestException(String message) {
        super(message);
    }
}
