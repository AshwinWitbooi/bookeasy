package com.example.bookeasy.exception;

/**
 * This is a custom exception class for handling UI-related exceptions in the BookEasy application.
 * It extends the RuntimeException class and provides a constructor to set a custom error message.
 * The getMessage() method is overridden to return the custom message when the exception is thrown.
 */
public class UiException extends RuntimeException {

    private final String message;
    private final String errorHeading;

    public UiException(String message, String errorHeading) {
        this.message = message;
        this.errorHeading = errorHeading;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public String getErrorHeading() {
        return errorHeading;
    }

}
