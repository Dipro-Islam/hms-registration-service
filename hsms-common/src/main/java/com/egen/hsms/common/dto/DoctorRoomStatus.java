package com.egen.hsms.common.dto;

public enum DoctorRoomStatus {
	
	PAUSE(0),
	RESUME(1);

    private final int value;

    DoctorRoomStatus(final int newValue) {
        value = newValue;
    }

    public int getValue() {
        return value;
    }
    
    public static DoctorRoomStatus parse(int id) {
    	DoctorRoomStatus status = null;
        for (DoctorRoomStatus item : DoctorRoomStatus.values()) {
            if (item.getValue()==id) {
            	status = item;
                break;
            }
        }
        return status;
    }
	
    public static boolean isValid(int id) {
        for (DoctorRoomStatus item : DoctorRoomStatus.values()) {
            if (item.getValue()==id) {
	            return true;
            }
        }
        return false;
    }
	
}
