package com.rafaelhluz.interest_calculator.controller.dto.response;

import java.math.BigDecimal;
import java.util.List;


public record LoanCalculationResponse(
        BigDecimal loanAmount,
        List<InstallmentResponse> installments
) {
}
