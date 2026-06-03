package com.rafaelhluz.interest_calculator.service;

import com.rafaelhluz.interest_calculator.controller.dto.request.CreateLoanRequest;
import com.rafaelhluz.interest_calculator.controller.dto.response.InstallmentResponse;
import com.rafaelhluz.interest_calculator.controller.dto.response.LoanCalculationResponse;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LoanCalculationService {

    private final LoanValidator validator;
    private final PaymentScheduleGenerator scheduleGenerator;
    private final InstallmentCalculator installmentCalculator;

    public LoanCalculationService(LoanValidator validator,
                                  PaymentScheduleGenerator scheduleGenerator,
                                  InstallmentCalculator installmentCalculator) {
        this.validator = validator;
        this.scheduleGenerator = scheduleGenerator;
        this.installmentCalculator = installmentCalculator;
    }

    public LoanCalculationResponse calculate(CreateLoanRequest request) {
        validator.validate(request);

        List<LocalDate> gridDates = scheduleGenerator.generateGridDates(
                request.startDate(),
                request.endDate(),
                request.firstPaymentDate()
        );

        List<InstallmentResponse> rows = installmentCalculator.calculate(gridDates, request);

        return new LoanCalculationResponse(request.loanAmount(), rows);
    }
}
