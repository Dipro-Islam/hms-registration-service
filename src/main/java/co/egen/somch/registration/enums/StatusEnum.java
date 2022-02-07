package co.egen.somch.registration.enums;

public enum StatusEnum {
	
	INITIALIZED("INITIALIZED"),
	PENDING("PENDING"),
	ENABLED("ENABLED"),
	DISABLED("DISABLED"),
	DELETED("DELETED");

	private final String value;
	
	StatusEnum(String value){
		this.value=value;
	}
	
	public String getValue() {
		return value;
	}
	
}
