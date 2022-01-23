package co.egen.somch.registration.enums;

public enum PateintTypeEnum {
	
	GENERAL("general"),
	VIP("VIP"),
	STUDENT("student");
	
	private final String value;
	
	PateintTypeEnum(String value){
		this.value=value;
	}
	
	public String getValue() {
		return value;
	}
}
