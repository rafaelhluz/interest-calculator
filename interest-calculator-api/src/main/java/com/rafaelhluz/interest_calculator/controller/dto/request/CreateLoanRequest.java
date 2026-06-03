package com.rafaelhluz.interest_calculator.controller.dto.request;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateLoanRequest(
        @NotNull LocalDate startDate,
        @NotNull LocalDate endDate,
        @NotNull LocalDate firstPaymentDate,
        @NotNull
        @DecimalMin(value = "0.01", message = "loanAmount must be greater than zero")
        BigDecimal loanAmount,
        @NotNull
        @DecimalMin(value = "0.0", inclusive = false, message = "interestRate must be greater than zero")
        @DecimalMax(value = "1000.0", message = "interestRate seems invalid (above 1000%)")
        BigDecimal interestRate
) {
}
