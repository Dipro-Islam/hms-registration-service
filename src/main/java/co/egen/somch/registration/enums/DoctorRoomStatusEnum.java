package co.egen.somch.registration.enums;

public enum DoctorRoomStatusEnum {
	
	PAUSE(0),
	RESUME(1);

    private final int value;

    DoctorRoomStatusEnum(final int newValue) {
        value = newValue;
    }

    public int getValue() {
        return value;
    }
    
    public static DoctorRoomStatusEnum parse(int id) {
    	DoctorRoomStatusEnum status = null;
        for (DoctorRoomStatusEnum item : DoctorRoomStatusEnum.values()) {
            if (item.getValue()==id) {
            	status = item;
                break;
            }
        }
        return status;
    }
	
    public static boolean isValid(int id) {
        for (DoctorRoomStatusEnum item : DoctorRoomStatusEnum.values()) {
            if (item.getValue()==id) {
	            return true;
            }
        }
        return false;
    }
	
}
