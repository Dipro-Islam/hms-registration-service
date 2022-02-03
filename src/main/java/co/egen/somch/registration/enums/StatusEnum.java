package co.egen.somch.registration.enums;

public enum StatusEnum {
	
	INITIALIZED("INITIALIZED"),
	PENDING("PENDING"),
	ENABLED("ENABLED"),
	DISABLED("DISABLED"),
	DELETED("DELETED");

	private final String key;
	
	StatusEnum(String key){
		this.key=key;
	}
	
	public String getKey() {
		return key;
	}
	
}
