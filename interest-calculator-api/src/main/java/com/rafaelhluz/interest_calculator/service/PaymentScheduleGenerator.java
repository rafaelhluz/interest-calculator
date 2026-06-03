package com.rafaelhluz.interest_calculator.service;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

@Component
public class PaymentScheduleGenerator {


    public List<LocalDate> generateGridDates(LocalDate startDate,
                                             LocalDate endDate,
                                             LocalDate firstPaymentDate) {
        TreeSet<LocalDate> dates = new TreeSet<>();
        dates.add(startDate);
        dates.add(endDate);

        LocalDate endOfMonth = lastDayOfMonth(startDate);
        while (!endOfMonth.isAfter(endDate)) {
            dates.add(endOfMonth);
            endOfMonth = lastDayOfMonth(endOfMonth.plusMonths(1));
        }

        dates.addAll(generatePaymentDates(firstPaymentDate, endDate));

        return new ArrayList<>(dates);
    }

    public List<LocalDate> generatePaymentDates(LocalDate firstPaymentDate,
                                                LocalDate endDate) {
        List<LocalDate> payments = new ArrayList<>();
        int targetDay = firstPaymentDate.getDayOfMonth();
        LocalDate cursor = firstPaymentDate;
        while (!cursor.isAfter(endDate)) {
            payments.add(cursor);
            cursor = nextPaymentDate(cursor, targetDay);
        }

        if (!payments.contains(endDate)) {
            payments.add(endDate);
        }
        return payments;
    }

    public boolean isPaymentDay(LocalDate date,
                                LocalDate firstPaymentDate,
                                LocalDate endDate) {
        if (date.equals(endDate)) {
            return true;
        }
        if (date.isBefore(firstPaymentDate)) {
            return false;
        }
        int targetDay = firstPaymentDate.getDayOfMonth();
        int expected = Math.min(targetDay, date.lengthOfMonth());
        return date.getDayOfMonth() == expected;
    }

    private LocalDate nextPaymentDate(LocalDate current, int targetDay) {
        LocalDate next = current.plusMonths(1);
        int day = Math.min(targetDay, next.lengthOfMonth());
        return next.withDayOfMonth(day);
    }

    private LocalDate lastDayOfMonth(LocalDate date) {
        return date.withDayOfMonth(date.lengthOfMonth());
    }
}
