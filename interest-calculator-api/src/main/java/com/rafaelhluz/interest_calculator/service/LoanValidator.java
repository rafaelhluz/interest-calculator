package com.rafaelhluz.interest_calculator.service;

import com.rafaelhluz.interest_calculator.controller.dto.request.CreateLoanRequest;
import com.rafaelhluz.interest_calculator.exception.InvalidLoanRequestException;
import org.springframework.stereotype.Component;

@Component
public class LoanValidator {

    public void validate(CreateLoanRequest request) {
        if (!request.endDate().isAfter(request.startDate())) {
            throw new InvalidLoanRequestException(
                    "endDate must be greater than startDate.");
        }
        if (!request.firstPaymentDate().isAfter(request.startDate())) {
            throw new InvalidLoanRequestException(
                    "firstPaymentDate must be greater than startDate.");
        }
        if (!request.firstPaymentDate().isBefore(request.endDate())) {
            throw new InvalidLoanRequestException(
                    "firstPaymentDate must be less than endDate.");
        }
    }
}
