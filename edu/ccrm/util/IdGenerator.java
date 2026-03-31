package edu.ccrm.util;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * A simple utility to generate unique, sequential IDs for entities.
 */
public class IdGenerator {
    private static final AtomicInteger studentIdCounter = new AtomicInteger(1000);
    private static final AtomicInteger instructorIdCounter = new AtomicInteger(500);

    public static int getNextStudentId() {
        return studentIdCounter.getAndIncrement();
    }
    
    public static int getNextInstructorId() {
        return instructorIdCounter.getAndIncrement();
    }
}

