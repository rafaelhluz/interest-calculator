package com.rafaelhluz.interest_calculator.service;

import com.rafaelhluz.interest_calculator.controller.dto.request.CreateLoanRequest;
import com.rafaelhluz.interest_calculator.controller.dto.response.InstallmentResponse;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Component
public class InstallmentCalculator {

    private static final BigDecimal DAY_BASIS = new BigDecimal("360");
    private static final MathContext CALC = new MathContext(20, RoundingMode.HALF_UP);
    private static final int MONEY_SCALE = 2;
    private static final RoundingMode MONEY_ROUNDING = RoundingMode.HALF_UP;
    private static final BigDecimal MONEY_ZERO = BigDecimal.ZERO.setScale(MONEY_SCALE, MONEY_ROUNDING);

    private final PaymentScheduleGenerator scheduleGenerator;

    public InstallmentCalculator(PaymentScheduleGenerator scheduleGenerator) {
        this.scheduleGenerator = scheduleGenerator;
    }

    public List<InstallmentResponse> calculate(List<LocalDate> gridDates,
                                               CreateLoanRequest request) {
        BigDecimal annualRate = toRate(request.interestRate());
        int totalInstallments = scheduleGenerator
                .generatePaymentDates(request.firstPaymentDate(), request.endDate())
                .size();

        BigDecimal fixedAmortization = request.loanAmount()
                .divide(BigDecimal.valueOf(totalInstallments), CALC);

        List<InstallmentResponse> rows = new ArrayList<>(gridDates.size());

        BigDecimal principalBalance = request.loanAmount();
        BigDecimal outstandingBalance = request.loanAmount();
        BigDecimal accruedInterest = BigDecimal.ZERO;
        int paidInstallments = 0;

        for (int i = 0; i < gridDates.size(); i++) {
            LocalDate currentDate = gridDates.get(i);
            LocalDate previousDate = i == 0 ? currentDate : gridDates.get(i - 1);

            if (i == 0) {
                rows.add(initialRow(currentDate, request.loanAmount()));
                continue;
            }

            long days = ChronoUnit.DAYS.between(previousDate, currentDate);

            BigDecimal periodInterest = computePeriodInterest(outstandingBalance, annualRate, days);
            accruedInterest = accruedInterest.add(periodInterest);
            outstandingBalance = outstandingBalance.add(periodInterest);

            boolean isPayment = scheduleGenerator.isPaymentDay(
                    currentDate, request.firstPaymentDate(), request.endDate());

            if (isPayment) {
                paidInstallments++;
                BigDecimal totalPayment = fixedAmortization.add(accruedInterest);
                principalBalance = principalBalance.subtract(fixedAmortization);
                outstandingBalance = principalBalance;

                rows.add(new InstallmentResponse(
                        currentDate,
                        scale(outstandingBalance),
                        paidInstallments,
                        totalInstallments,
                        scale(totalPayment),
                        scale(fixedAmortization),
                        scale(principalBalance),
                        scale(periodInterest),
                        MONEY_ZERO,
                        scale(accruedInterest)
                ));

                accruedInterest = BigDecimal.ZERO;

            } else {
                rows.add(new InstallmentResponse(
                        currentDate,
                        scale(outstandingBalance),
                        null,
                        null,
                        MONEY_ZERO,
                        MONEY_ZERO,
                        scale(principalBalance),
                        scale(periodInterest),
                        scale(accruedInterest),
                        MONEY_ZERO
                ));
            }
        }

        return rows;
    }

    private InstallmentResponse initialRow(LocalDate date, BigDecimal principal) {
        return new InstallmentResponse(
                date,
                scale(principal),
                null,
                null,
                MONEY_ZERO,
                MONEY_ZERO,
                scale(principal),
                MONEY_ZERO,
                MONEY_ZERO,
                MONEY_ZERO
        );
    }

    private BigDecimal computePeriodInterest(BigDecimal outstandingBalance,
                                             BigDecimal annualRate,
                                             long days) {
        double base = BigDecimal.ONE.add(annualRate, CALC).doubleValue();
        double factor = Math.pow(base, days / DAY_BASIS.doubleValue()) - 1.0;
        return outstandingBalance.multiply(BigDecimal.valueOf(factor), CALC);
    }

    private BigDecimal toRate(BigDecimal percent) {
        return percent.divide(BigDecimal.valueOf(100), CALC);
    }

    private BigDecimal scale(BigDecimal value) {
        return value.setScale(MONEY_SCALE, MONEY_ROUNDING);
    }
}