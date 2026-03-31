package edu.ccrm.exception;

// DEMONSTRATES: Custom Checked Exception
public class MaxCreditLimitExceededException extends CcrnException {
    public MaxCreditLimitExceededException(String message) {
        super(message);
    }
}

