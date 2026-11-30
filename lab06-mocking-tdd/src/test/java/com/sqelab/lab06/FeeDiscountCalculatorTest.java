package com.sqelab.lab06;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class FeeDiscountCalculatorTest {

    // We create the object here. It will fail to compile at first because 
    // the FeeDiscountCalculator class doesn't exist yet!
    private final FeeDiscountCalculator calculator = new FeeDiscountCalculator();

    // R5: Negative fee is rejected
    @Test
    void negativeFeeThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateDiscount(-1, false);
        });
    }

    // R1: Fee below 30,000 gets no discount
    @Test
    void below30000GetsNoDiscount() {
        assertEquals(0, calculator.calculateDiscount(29999, false));
    }

    // R2: Fee from 30,000 to 59,999 gets 5% discount
    @Test
    void exactly30000Gets5Percent() {
        // 30000 * 5% = 1500
        assertEquals(1500, calculator.calculateDiscount(30000, false));
    }

    @Test
    void exactly59999Gets5Percent() {
        // 59999 * 5% = 2999.95. Since we return an int, it truncates to 2999.
        assertEquals(2999, calculator.calculateDiscount(59999, false));
    }

    // R3: Fee of 60,000 or more gets 10% discount
    @Test
    void exactly60000Gets10Percent() {
        // 60000 * 10% = 6000
        assertEquals(6000, calculator.calculateDiscount(60000, false));
    }

    // R4: Sibling gets extra 5% on any fee
    @Test
    void siblingGetsExtra5Percent() {
        // 30000 fee. Base 5% + Sibling 5% = 10% total. 30000 * 10% = 3000.
        assertEquals(3000, calculator.calculateDiscount(30000, true));
    }
}