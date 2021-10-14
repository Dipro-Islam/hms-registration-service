package com.egen.hsms.registration.dto;

public enum AppointmentStatus {

    PENDING(1),
    REFERRED(2),
    COMPLETE(3);

    private final int value;

    AppointmentStatus(final int newValue) {
        value = newValue;
    }

    public int getValue() {
        return value;
    }
}
