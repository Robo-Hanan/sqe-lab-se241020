package com.sqelab.lab07;

public class LibraryFineCalculator {

    public int calculateFine(int daysLate, boolean isStaff) {
        if (daysLate < 0) {
            throw new IllegalArgumentException("Days late cannot be negative");
        }
        int fine = daysLate * 5;
        if (daysLate > 14) {
            fine = fine + 100;
        }
        if (isStaff) {
            fine = fine / 2;
        }
        return fine;
    }
}
