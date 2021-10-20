package com.egen.hsms.registration.dto;

public enum AppointmentStatus {

    PENDING(1),
    PATIENT_ROOM_IN(2),
    PATIENT_ROOM_OUT(3),
	ABSENT(4),
	CANCEL(5),
	REFERRED(6);

    private final int value;

    AppointmentStatus(final int newValue) {
        value = newValue;
    }

    public int getValue() {
        return value;
    }
}
