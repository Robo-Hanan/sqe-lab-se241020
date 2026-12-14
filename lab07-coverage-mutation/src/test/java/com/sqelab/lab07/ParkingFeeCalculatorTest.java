package com.sqelab.lab07;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ParkingFeeCalculatorTest {

    private final ParkingFeeCalculator calculator = new ParkingFeeCalculator();

    @Test
    void shortStayCostsTwentyPerHour() {
        assertEquals(60, calculator.calculateFee(3, false));
    }

    @Test
    void oneHourIsTheSmallestValidStay() {
        assertEquals(20, calculator.calculateFee(1, false));
    }

    @Test
    void fiveHoursGetsNoDiscount() {
        // boundary: exactly 5 hours is NOT "more than 5"
        assertEquals(100, calculator.calculateFee(5, false));
    }

    @Test
    void sixHoursGetsThirtyRupeesOff() {
        // 6 x 20 = 120, minus 30 = 90
        assertEquals(90, calculator.calculateFee(6, false));
    }

    @Test
    void memberGetsTenPercentOffAShortStay() {
        // 60 - 60 / 10 = 54
        assertEquals(54, calculator.calculateFee(3, true));
    }

    @Test
    void memberGetsBothDiscountsOnALongStay() {
        // 7 x 20 = 140, minus 30 = 110, minus 110 / 10 = 99
        assertEquals(99, calculator.calculateFee(7, true));
    }

    @Test
    void zeroHoursIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateFee(0, false));
    }

    @Test
    void negativeHoursIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateFee(-2, false));
    }
}
