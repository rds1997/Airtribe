package com.airtribe.learntrack.util;

public class IdGenerator {

    private static int studentIdCounter    = 0;
    private static int courseIdCounter     = 0;
    private static int enrollmentIdCounter = 0;
    private static int trainerIdCounter    = 0;

    private IdGenerator() {}

    public static int getNextStudentId()    { return ++studentIdCounter; }
    public static int getNextCourseId()     { return ++courseIdCounter; }
    public static int getNextEnrollmentId() { return ++enrollmentIdCounter; }
    public static int getNextTrainerId()    { return ++trainerIdCounter; }

    public static int currentStudentId()    { return studentIdCounter; }
    public static int currentCourseId()     { return courseIdCounter; }
    public static int currentEnrollmentId() { return enrollmentIdCounter; }
}