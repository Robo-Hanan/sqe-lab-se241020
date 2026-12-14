package com.sqelab.lab07;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class LibraryFineStrongTest {

    private final LibraryFineCalculator calculator = new LibraryFineCalculator();

    @Test
    void zeroDaysLateHasNoFine() {
        // lower boundary: 0 is valid (kills  daysLate < 0  ->  daysLate <= 0)
        assertEquals(0, calculator.calculateFine(0, false));
    }

    @Test
    void oneDayLateCostsFiveRupees() {
        assertEquals(5, calculator.calculateFine(1, false));
    }

    @Test
    void fourteenDaysLateHasNoPenalty() {
        // upper boundary: 14 is NOT "more than 14" (kills  > 14  ->  >= 14)
        assertEquals(70, calculator.calculateFine(14, false));
    }

    @Test
    void fifteenDaysLateAddsTheHundredRupeePenalty() {
        // 15 x 5 + 100 = 175 (kills  + 100  ->  - 100)
        assertEquals(175, calculator.calculateFine(15, false));
    }

    @Test
    void thirtyDaysLateCostsTwoHundredFifty() {
        assertEquals(250, calculator.calculateFine(30, false));
    }

    @Test
    void staffPayHalfRoundedDown() {
        // 3 x 5 = 15, 15 / 2 = 7 (rounded down)
        assertEquals(7, calculator.calculateFine(3, true));
    }

    @Test
    void staffPayHalfOfTheFineWithPenalty() {
        // (15 x 5 + 100) / 2 = 175 / 2 = 87
        assertEquals(87, calculator.calculateFine(15, true));
    }

    @Test
    void minusOneDayIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateFine(-1, false));
    }
}
