package com.sqelab.lab07;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LibraryFineWeakTest {

    private final LibraryFineCalculator calculator = new LibraryFineCalculator();

    @Test
    void lateBookHasAFine() {
        assertTrue(calculator.calculateFine(3, false) > 0);
    }

    @Test
    void veryLateBookHasABigFine() {
        assertTrue(calculator.calculateFine(30, false) > 0);
    }

    @Test
    void staffPayLess() {
        assertTrue(calculator.calculateFine(3, true) < 15);
    }

    @Test
    void negativeDaysAreRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateFine(-1, false));
    }
}
