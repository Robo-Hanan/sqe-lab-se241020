package com.sqelab.lab07;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MarksAnalyzerTest {

    private final MarksAnalyzer analyzer = new MarksAnalyzer();

    // ---------- normal cases ----------

    @Test
    void returnsTheHighestOfSeveralValidMarks() {
        assertEquals(88, analyzer.highestValidMark(new int[] {45, 88, 72}));
    }

    @Test
    void highestMarkCanBeFirstInTheArray() {
        // checks that a later, smaller mark does not replace the highest
        assertEquals(90, analyzer.highestValidMark(new int[] {90, 10, 50}));
    }

    @Test
    void singleValidMarkIsReturned() {
        assertEquals(55, analyzer.highestValidMark(new int[] {55}));
    }

    // ---------- boundary values of a valid mark (0 and 100) ----------

    @Test
    void zeroIsAValidMark() {
        // kills  mark >= 0  ->  mark > 0
        assertEquals(0, analyzer.highestValidMark(new int[] {0}));
    }

    @Test
    void hundredIsAValidMark() {
        // kills  mark <= 100  ->  mark < 100
        assertEquals(100, analyzer.highestValidMark(new int[] {100}));
    }

    @Test
    void minusOneIsIgnored() {
        assertEquals(40, analyzer.highestValidMark(new int[] {-1, 40}));
    }

    @Test
    void hundredAndOneIsIgnored() {
        assertEquals(40, analyzer.highestValidMark(new int[] {101, 40}));
    }

    // ---------- invalid marks only / empty / null ----------

    @Test
    void onlyInvalidMarksReturnMinusOne() {
        assertEquals(-1, analyzer.highestValidMark(new int[] {-5, 150, 101, -1}));
    }

    @Test
    void emptyArrayReturnsMinusOne() {
        assertEquals(-1, analyzer.highestValidMark(new int[] {}));
    }

    @Test
    void invalidMarkHigherThanValidOnesIsIgnored() {
        assertEquals(99, analyzer.highestValidMark(new int[] {99, 250, -20}));
    }

    @Test
    void nullArrayIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> analyzer.highestValidMark(null));
    }
}
