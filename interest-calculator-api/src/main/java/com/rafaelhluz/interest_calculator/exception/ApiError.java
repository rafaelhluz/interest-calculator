package com.rafaelhluz.interest_calculator.exception;

import java.time.OffsetDateTime;
import java.util.List;


public record ApiError(
        OffsetDateTime timestamp,
        int status,
        String error,
        String message,
        List<FieldViolation> violations
) {

    public record FieldViolation(String field, String message) {
    }

    public static ApiError of(int status, String error, String message) {
        return new ApiError(OffsetDateTime.now(), status, error, message, List.of());
    }

    public static ApiError of(int status, String error, String message, List<FieldViolation> violations) {
        return new ApiError(OffsetDateTime.now(), status, error, message, violations);
    }
}

