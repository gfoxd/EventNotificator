package com.EventNotificator.EventNotificator.Exeptions;

public class InsufficientRightsException extends RuntimeException {
    public InsufficientRightsException(String message) {
        super(message);
    }
}
