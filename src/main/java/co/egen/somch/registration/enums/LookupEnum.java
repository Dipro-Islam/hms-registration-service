package co.egen.somch.registration.enums;

public enum LookupEnum {
	
	MARITAL("marital status"),
	GENDER("gender"),
	DISTRICT("district"),
	REG_TYPE("registration type"),
	PATIENT_TYPE("patient type");
	
	

	private final String name;
	
	LookupEnum(String name){
		this.name=name;
	}
	
	public String getValue() {
		return name;
	}
	
}
