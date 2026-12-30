package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GradeCalculatorTest {

    private final GradeCalculator calculator = new GradeCalculator();

    @Test
    void givesTheRightGradeAtEachBoundary() {
        assertEquals("A", calculator.gradeFor(80));
        assertEquals("B", calculator.gradeFor(79));
        assertEquals("B", calculator.gradeFor(60));
        assertEquals("C", calculator.gradeFor(59));
        assertEquals("C", calculator.gradeFor(40));
        assertEquals("Fail", calculator.gradeFor(39));
    }

    @Test
    void rejectsMarksOutsideTheRange() {
        assertThrows(IllegalArgumentException.class, () -> calculator.gradeFor(-1));
        assertThrows(IllegalArgumentException.class, () -> calculator.gradeFor(101));
    }
}
