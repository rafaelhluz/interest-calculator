package com.rafaelhluz.interest_calculator.service;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PaymentScheduleGeneratorTest {

    private final PaymentScheduleGenerator generator = new PaymentScheduleGenerator();

    @Test
    void includesStartEndAndEndOfMonthDates() {
        List<LocalDate> dates = generator.generateGridDates(
                LocalDate.of(2024, 1, 15),
                LocalDate.of(2024, 4, 10),
                LocalDate.of(2024, 2, 15)
        );
        assertTrue(dates.contains(LocalDate.of(2024, 1, 15)));
        assertTrue(dates.contains(LocalDate.of(2024, 1, 31)));
        assertTrue(dates.contains(LocalDate.of(2024, 2, 29)));
        assertTrue(dates.contains(LocalDate.of(2024, 3, 31)));
        assertTrue(dates.contains(LocalDate.of(2024, 4, 10)));
    }

    @Test
    void datesAreOrderedAndDeduplicated() {
        List<LocalDate> dates = generator.generateGridDates(
                LocalDate.of(2024, 1, 31),
                LocalDate.of(2024, 5, 31),
                LocalDate.of(2024, 2, 29)
        );
        for (int i = 1; i < dates.size(); i++) {
            assertTrue(dates.get(i - 1).isBefore(dates.get(i)),
                    "Dates out of order at " + i);
        }
    }

    @Test
    void installmentRollsToLastDayOfMonthWhenDayDoesNotExist() {
        List<LocalDate> payments = generator.generatePaymentDates(
                LocalDate.of(2024, 1, 31),
                LocalDate.of(2024, 4, 30)
        );
        assertEquals(LocalDate.of(2024, 1, 31), payments.get(0));
        assertEquals(LocalDate.of(2024, 2, 29), payments.get(1));
        assertEquals(LocalDate.of(2024, 3, 31), payments.get(2));
        assertEquals(LocalDate.of(2024, 4, 30), payments.get(3));
    }

    @Test
    void isPaymentDayTreatsEndDateAsPayment() {
        LocalDate first = LocalDate.of(2024, 2, 10);
        LocalDate end = LocalDate.of(2024, 5, 7);
        assertTrue(generator.isPaymentDay(end, first, end));
        assertTrue(generator.isPaymentDay(LocalDate.of(2024, 3, 10), first, end));
        assertFalse(generator.isPaymentDay(LocalDate.of(2024, 3, 31), first, end));
    }
}
