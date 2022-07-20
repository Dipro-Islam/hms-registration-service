package co.egen.somch.registration.enums;

/**
 * Instruction: if update this please update the value in Frontend enum as well
 * An employee access in application
 * */
public enum AccessEnum {
	
	APPROVE_REQUISITION("APPROVE_REQUISITION"),
	APPROVE_DEMAND("APPROVE_DEMAND");
	
	private final String value;
	
	AccessEnum(String value) {
		this.value = value;
	}
	
	public String getValue() {
		return value;
	}
	
}
