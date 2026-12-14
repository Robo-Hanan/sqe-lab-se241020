package com.sqelab.lab07;

public class MarksAnalyzer {

    public int highestValidMark(int[] marks) {
        if (marks == null) {
            throw new IllegalArgumentException("Marks must not be null");
        }
        int highest = -1;
        for (int mark : marks) {
            if (mark >= 0 && mark <= 100 && mark > highest) {
                highest = mark;
            }
        }
        return highest;
    }
}
