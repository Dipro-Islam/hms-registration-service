package com.egen.hsms.registration.dto;

public enum AppointmentStatus {

    PENDING(1),
    PATIENT_ROOM_IN(2),
    PATIENT_ROOM_OUT(3),
	ABSENT(4),
	CANCEL(9),
	REFERRED(6),
	COMPLETED(7);

    private final int value;

    AppointmentStatus(final int newValue) {
        value = newValue;
    }

    public int getValue() {
        return value;
    }
    
    public static AppointmentStatus parse(int id) {
    	AppointmentStatus status = null;
        for (AppointmentStatus item : AppointmentStatus.values()) {
            if (item.getValue()==id) {
            	status = item;
                break;
            }
        }
        return status;
    }
}
