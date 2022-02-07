package co.egen.somch.registration.proxy.file_service;

public enum FileStatusEnum {
	
	Pending("Pending"),
	Deleted("Deleted");
	
	private final String value;
	
	FileStatusEnum(String value){
		this.value=value;
	}
	
	public String getValue() {
		return value;
	}
}
