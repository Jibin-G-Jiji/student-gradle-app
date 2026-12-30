package com.example;

/** Converts a mark (0 to 100) into a grade. */
public class GradeCalculator {

    public String gradeFor(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }
        if (marks >= 80) {
            return "A";
        }
        if (marks >= 60) {
            return "B";
        }
        if (marks >= 40) {
            return "C";
        }
        return "Fail";
    }
}
