package co.egen.somch.registration.enums;

public enum DoctorRoomStatusEnum {
	
	PAUSE("PAUSE"),
	RESUME("RESUME");
    
    private final String key;
	
    DoctorRoomStatusEnum(String key){
        this.key=key;
    }
    
    public String getKey() {
        return key;
    }
    
    public static DoctorRoomStatusEnum getEnum(String key) {
        for (DoctorRoomStatusEnum item : DoctorRoomStatusEnum.values()) {
            if (item.getKey().equals(key)) {
            	return item;
            }
        }
        return null;
    }
	
    public static boolean isValidKey(String key) {
        for (DoctorRoomStatusEnum item : DoctorRoomStatusEnum.values()) {
            if (item.getKey().equals(key)) {
	            return true;
            }
        }
        return false;
    }
	
}
