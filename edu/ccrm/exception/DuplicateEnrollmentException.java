package edu.ccrm.exception;

// DEMONSTRATES: Custom Checked Exception
public class DuplicateEnrollmentException extends CcrnException {
    public DuplicateEnrollmentException(String message) {
        super(message);
    }
}

