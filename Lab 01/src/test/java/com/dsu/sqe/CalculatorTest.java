package com.dsu.sqe;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    // --- ADD TESTS ---
    @Test
    void testAddPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void testAddNegative() {
        assertEquals(-5, calc.add(-2, -3));
    }

    // --- SUBTRACT TESTS ---
    @Test
    void testSubtractPositive() {
        assertEquals(2, calc.subtract(5, 3));
    }

    @Test
    void testSubtractNegativeResult() {
        assertEquals(-2, calc.subtract(3, 5));
    }

    // --- MULTIPLY TESTS ---
    @Test
    void testMultiplyPositive() {
        assertEquals(20, calc.multiply(4, 5));
    }

    @Test
    void testMultiplyByZero() {
        assertEquals(0, calc.multiply(10, 0));
    }

    // --- DIVIDE TESTS ---
    @Test
    void testDividePositive() {
        assertEquals(2, calc.divide(6, 3));
    }

    @Test
    void testDivideByZeroThrowsException() {
        assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
    }
}