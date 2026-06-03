package com.rafaelhluz.interest_calculator.controller;

import com.rafaelhluz.interest_calculator.controller.dto.request.CreateLoanRequest;
import com.rafaelhluz.interest_calculator.controller.dto.response.LoanCalculationResponse;
import com.rafaelhluz.interest_calculator.service.LoanCalculationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loans")
@CrossOrigin(origins = "*")
public class LoanController {

    private final LoanCalculationService loanCalculationService;

    public LoanController(LoanCalculationService loanCalculationService) {
        this.loanCalculationService = loanCalculationService;
    }

    @PostMapping("/calculate")
    public ResponseEntity<LoanCalculationResponse> calculate(
            @Valid @RequestBody CreateLoanRequest request) {
        return ResponseEntity.ok(loanCalculationService.calculate(request));
    }
}