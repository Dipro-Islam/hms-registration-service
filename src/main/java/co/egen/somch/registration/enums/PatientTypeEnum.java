package co.egen.somch.registration.enums;

public enum PatientTypeEnum {
	
	GENERAL("general"),
	VIP("V.I.P."),
	STUDENT("student"),
	FREEDOM_FIGHTER("freedom fighter");

	private final String value;
	
	PatientTypeEnum(String value){
		this.value=value;
	}
	
	public String getValue() {
		return value;
	}
}
