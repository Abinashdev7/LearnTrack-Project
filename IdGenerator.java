package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentIdCounter = 100;
    private static int courseIdCounter = 500;
    private static int enrollmentIdCounter = 1000;

    // Generate next Student ID
    public static int getNextStudentId() {
        return ++studentIdCounter;
    }

    // Generate next Course ID
    public static int getNextCourseId() {
        return ++courseIdCounter;
    }

    // Generate next Enrollment ID
    public static int getNextEnrollmentId() {
        return ++enrollmentIdCounter;
    }
}
