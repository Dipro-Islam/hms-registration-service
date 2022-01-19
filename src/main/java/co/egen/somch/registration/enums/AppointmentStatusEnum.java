package co.egen.somch.registration.enums;

public enum AppointmentStatusEnum {

    PENDING(1),
    PATIENT_ROOM_IN(2),
    PATIENT_ROOM_OUT(3),
	ABSENT(4),
	CANCEL(9),
	REFERRED(6),
	COMPLETED(7);

    private final int value;

    AppointmentStatusEnum(final int newValue) {
        value = newValue;
    }

    public int getValue() {
        return value;
    }
    
    public static AppointmentStatusEnum parse(int id) {
    	AppointmentStatusEnum status = null;
        for (AppointmentStatusEnum item : AppointmentStatusEnum.values()) {
            if (item.getValue()==id) {
            	status = item;
                break;
            }
        }
        return status;
    }
}
