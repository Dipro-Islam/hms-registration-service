package co.egen.somch.registration.enums;

/**
 * Instruction: if update this please update the value in Frontend enum as well
 * Resource on which employee will have access
 * */
public enum ResourceEnum {
	
	HOSPITAL("hospital"),
	BRANCH("branch"),
	DEPARTMENT("department"),
	ROOM("room");
	
	private final String value;
	
	ResourceEnum(String value) {
		this.value = value;
	}
	
	public String getValue() {
		return value;
	}
	
}
