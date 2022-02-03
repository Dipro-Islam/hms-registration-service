package co.egen.somch.registration.enums;

public enum PateintTypeEnum {
	
	GENERAL("general"),
	VIP("VIP"),
	STUDENT("student");
	
	private final String key;
	
	PateintTypeEnum(String key){
		this.key=key;
	}
	
	public String getKey() {
		return key;
	}
}
