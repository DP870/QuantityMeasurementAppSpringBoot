package com.app.quantitymeasurement.exception;

/**
 * Custom exception for all domain-level errors in the quantity
 * measurement application.
 * Caught by GlobalExceptionHandler and returned as HTTP 400 (Status Code)
 */
public class QuantityMeasurementException extends RuntimeException {

    public QuantityMeasurementException(String message) {
        super(message);
    }

    public QuantityMeasurementException(String message, Throwable cause) {
        super(message, cause);
    }
}