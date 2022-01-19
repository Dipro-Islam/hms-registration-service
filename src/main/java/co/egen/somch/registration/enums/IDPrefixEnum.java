package co.egen.somch.registration.enums;

public enum IDPrefixEnum {
	
	REGISTRATION("01"),
	APPOINTMENT("02"),
	ADMISSION("03"),
	TICKET("04");
	
	private final String value;
	
	IDPrefixEnum(String value){
		this.value=value;
		
	}

	public String getValue() {
		return value;
	}

}
