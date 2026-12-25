package com.sqelab.lab08;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Calculates semester fees, fee status and installments for students.
 */
public final class FeeService {

    /** Fee charged for one credit hour. */
    private static final double FEE_PER_CREDIT = 5000;

    /** Largest number of credit hours a student may take. */
    private static final int MAX_CREDITS = 21;

    /** Share of the fee that a scholarship removes. */
    private static final double SCHOLARSHIP_DISCOUNT = 0.25;

    /** Fine added for each day the fee is late. */
    private static final double LATE_FEE_PER_DAY = 200;

    /** Number of late days after which the extra penalty applies. */
    private static final int LATE_PENALTY_DAYS = 30;

    /** Extra penalty for paying more than LATE_PENALTY_DAYS late. */
    private static final double LATE_PENALTY = 5000;

    /** Largest number of installments allowed. */
    private static final int MAX_INSTALLMENTS = 4;

    /** Message used when an argument is out of range. */
    private static final String INVALID_INPUT = "Invalid input";

    /** Logger for this class. */
    private static final Logger LOGGER =
            Logger.getLogger(FeeService.class.getName());

    /**
     * Calculates the total fee for a semester.
     *
     * @param credits  credit hours taken, from 1 to 21
     * @param isScholar true if the student has a scholarship
     * @param lateDays number of days the payment is late
     * @return the total fee
     */
    public double calculateTotalFee(final int credits,
            final boolean isScholar, final int lateDays) {
        if (credits <= 0 || credits > MAX_CREDITS) {
            throw new IllegalArgumentException(INVALID_INPUT);
        }
        double fee = credits * FEE_PER_CREDIT;
        if (isScholar) {
            fee = fee - fee * SCHOLARSHIP_DISCOUNT;
        }
        fee = fee + lateFine(lateDays);
        LOGGER.log(Level.FINE, "Fee calculated: {0}", fee);
        return fee;
    }

    /**
     * Returns the fine for a late payment.
     *
     * @param lateDays number of days the payment is late
     * @return the fine, or 0 when the payment is on time
     */
    private double lateFine(final int lateDays) {
        if (lateDays <= 0) {
            return 0;
        }
        double fine = lateDays * LATE_FEE_PER_DAY;
        if (lateDays > LATE_PENALTY_DAYS) {
            fine = fine + LATE_PENALTY;
        }
        return fine;
    }

    /**
     * Tells whether a fee is paid, partly paid or unpaid.
     *
     * @param paid  amount the student has paid, not negative
     * @param total total fee
     * @return PAID, PARTIAL or UNPAID
     */
    public String feeStatus(final double paid, final double total) {
        if (paid < 0) {
            throw new IllegalArgumentException(INVALID_INPUT);
        }
        if (paid >= total) {
            return "PAID";
        }
        if (paid > 0) {
            return "PARTIAL";
        }
        return "UNPAID";
    }

    /**
     * Splits a fee into equal installments, rounded up.
     *
     * @param total total fee
     * @param parts number of installments, from 1 to 4
     * @return the amount of one installment
     */
    public double installment(final double total, final int parts) {
        if (parts < 1 || parts > MAX_INSTALLMENTS) {
            throw new IllegalArgumentException(INVALID_INPUT);
        }
        return Math.ceil(total / parts);
    }
}
