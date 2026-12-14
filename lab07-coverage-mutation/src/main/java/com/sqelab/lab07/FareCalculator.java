package com.sqelab.lab07;

public class FareCalculator {

    public int calculateFare(int distanceKm, boolean isStudent) {
        if (distanceKm <= 0) {
            throw new IllegalArgumentException("Distance must be positive");
        }
        int fare = 50;
        if (distanceKm > 10) {
            fare = fare + 20 + (distanceKm - 10) * 8;
        }
        if (isStudent) {
            fare = fare / 2;
        }
        return fare;
    }
}
