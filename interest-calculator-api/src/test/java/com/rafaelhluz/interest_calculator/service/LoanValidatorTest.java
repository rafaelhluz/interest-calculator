package com.rafaelhluz.interest_calculator.service;

import com.rafaelhluz.interest_calculator.controller.dto.request.CreateLoanRequest;
import com.rafaelhluz.interest_calculator.exception.InvalidLoanRequestException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LoanValidatorTest {

    private final LoanValidator validator = new LoanValidator();

    @Test
    void acceptsRequestWithConsistentDates() {
        CreateLoanRequest request = new CreateLoanRequest(
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 12, 31),
                LocalDate.of(2024, 2, 1),
                new BigDecimal("10000.00"),
                new BigDecimal("12.0")
        );
        assertDoesNotThrow(() -> validator.validate(request));
    }

    @Test
    void rejectsWhenEndDateNotGreaterThanStart() {
        CreateLoanRequest request = new CreateLoanRequest(
                LocalDate.of(2024, 6, 1),
                LocalDate.of(2024, 6, 1),
                LocalDate.of(2024, 7, 1),
                new BigDecimal("1000"),
                new BigDecimal("10")
        );
        assertThrows(InvalidLoanRequestException.class, () -> validator.validate(request));
    }

    @Test
    void rejectsWhenFirstPaymentNotGreaterThanStart() {
        CreateLoanRequest request = new CreateLoanRequest(
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 12, 31),
                LocalDate.of(2024, 1, 1),
                new BigDecimal("1000"),
                new BigDecimal("10")
        );
        assertThrows(InvalidLoanRequestException.class, () -> validator.validate(request));
    }

    @Test
    void rejectsWhenFirstPaymentNotLessThanEnd() {
        CreateLoanRequest request = new CreateLoanRequest(
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2024, 12, 31),
                LocalDate.of(2024, 12, 31),
                new BigDecimal("1000"),
                new BigDecimal("10")
        );
        assertThrows(InvalidLoanRequestException.class, () -> validator.validate(request));
    }
}
