package com.sqelab.lab07;

public class ParkingFeeCalculator {

    public int calculateFee(int hours, boolean isMember) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Hours must be positive");
        }
        int fee = hours * 20;
        if (hours > 5) {
            fee = fee - 30;
        }
        if (isMember) {
            fee = fee - fee / 10;
        }
        return fee;
    }
}
