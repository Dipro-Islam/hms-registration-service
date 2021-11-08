package com.egen.hsms.common.dto;

public enum IDPrefix {
	
	REGISTRATION("01"),
	APPOINTMENT("02"),
	ADMISSION("03"),
	TICKET("04");
	
	private final String value;
	
	IDPrefix(String value){
		this.value=value;
		
	}

	public String getValue() {
		return value;
	}
	
	

}
