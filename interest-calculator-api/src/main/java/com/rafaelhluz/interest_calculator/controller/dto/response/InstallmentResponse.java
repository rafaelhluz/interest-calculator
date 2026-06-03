package com.rafaelhluz.interest_calculator.controller.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

public record InstallmentResponse(
        LocalDate referenceDate,
        BigDecimal outstandingBalance,
        Integer installmentNumber,
        Integer totalInstallments,
        BigDecimal total,
        BigDecimal amortization,
        BigDecimal principalBalance,
        BigDecimal periodInterest,
        BigDecimal accruedInterest,
        BigDecimal paid
) {
}
