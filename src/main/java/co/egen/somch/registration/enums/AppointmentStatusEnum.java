package co.egen.somch.registration.enums;

public enum AppointmentStatusEnum {

    PENDING("PENDING"),
    PATIENT_ROOM_IN("PATIENT_ROOM_IN"),
    PATIENT_ROOM_OUT("PATIENT_ROOM_OUT"),
	ABSENT("ABSENT"),
	CANCEL("CANCEL"),
	REFERRED("REFERRED"),
	COMPLETED("COMPLETED");
	
	private final String key;
	AppointmentStatusEnum(String key){
		this.key=key;
	}
	
    public String getKey() {
        return key;
    }
    
    public static AppointmentStatusEnum parse(String id) {
    	AppointmentStatusEnum status = null;
        for (AppointmentStatusEnum item : AppointmentStatusEnum.values()) {
            if (item.getKey() == id) {
            	status = item;
                break;
            }
        }
        return status;
    }
}
