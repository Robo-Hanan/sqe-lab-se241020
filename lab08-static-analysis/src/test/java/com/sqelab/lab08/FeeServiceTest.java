package com.sqelab.lab08;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class FeeServiceTest {

    private final FeeService service = new FeeService();

    @Test
    void normalStudentPaysFeePerCredit() {
        assertEquals(90000.0, service.calculateTotalFee(18, false, 0));
    }

    @Test
    void scholarGetsTwentyFivePercentOff() {
        assertEquals(67500.0, service.calculateTotalFee(18, true, 0));
    }

    @Test
    void lateFeeIsAddedPerDay() {
        assertEquals(92000.0, service.calculateTotalFee(18, false, 10));
    }

    @Test
    void extraPenaltyAfterThirtyLateDays() {
        assertEquals(101200.0, service.calculateTotalFee(18, false, 31));
    }

    @Test
    void creditsOutsideOneToTwentyOneAreRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> service.calculateTotalFee(0, false, 0));
        assertThrows(IllegalArgumentException.class,
                () -> service.calculateTotalFee(22, false, 0));
    }

    @Test
    void feeStatusDependsOnAmountPaid() {
        assertEquals("PAID", service.feeStatus(90000, 90000));
        assertEquals("PARTIAL", service.feeStatus(1000, 90000));
        assertEquals("UNPAID", service.feeStatus(0, 90000));
        assertThrows(IllegalArgumentException.class,
                () -> service.feeStatus(-1, 90000));
    }

    @Test
    void installmentIsRoundedUp() {
        assertEquals(33334.0, service.installment(100000, 3));
        assertThrows(IllegalArgumentException.class,
                () -> service.installment(100000, 5));
    }
}
