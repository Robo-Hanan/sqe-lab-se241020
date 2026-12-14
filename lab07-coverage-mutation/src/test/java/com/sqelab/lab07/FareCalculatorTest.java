package com.sqelab.lab07;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class FareCalculatorTest {

    private final FareCalculator calculator = new FareCalculator();

    @Test
    void shortTripCostsTheBaseFare() {
        assertEquals(50, calculator.calculateFare(5, false));
    }

    @Test
    void oneKilometreIsTheSmallestValidTrip() {
        assertEquals(50, calculator.calculateFare(1, false));
    }

    @Test
    void tenKilometresIsStillTheBaseFare() {
        assertEquals(50, calculator.calculateFare(10, false));
    }

    @Test
    void elevenKilometresPaysTheSurchargeAndOneExtraKilometre() {
        assertEquals(78, calculator.calculateFare(11, false));
    }

    @Test
    void twentyKilometresPaysTheSurchargeAndTenExtraKilometres() {
        assertEquals(150, calculator.calculateFare(20, false));
    }

    @Test
    void studentPaysHalfOnAShortTrip() {
        assertEquals(25, calculator.calculateFare(5, true));
    }

    @Test
    void studentPaysHalfOnALongTrip() {
        assertEquals(75, calculator.calculateFare(20, true));
    }

    @Test
    void zeroDistanceIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateFare(0, false));
    }

    @Test
    void negativeDistanceIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateFare(-5, false));
    }
}
