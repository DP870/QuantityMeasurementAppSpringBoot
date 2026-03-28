package com.app.quantitymeasurement.model;

/**
 * Enum representing all supported operation types.
 */
public enum OperationType {
    ADD,
    SUBTRACT,
    MULTIPLY,
    DIVIDE,
    COMPARE,
    CONVERT;
    public String getDisplayName() {
        return this.name().toLowerCase();
    }
}