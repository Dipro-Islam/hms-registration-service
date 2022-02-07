package co.egen.somch.registration.proxy.file_service;

public enum FileTypeEnum {
	
	PatientPrescription("PatientPrescription"),
	PatientTestReport("PatientTestReport"),
	PatientProfilePicture("PatientProfilePicture"),
	EmployeeProfilePicture("EmployeeProfilePicture"),
	EmployeeSignature("EmployeeSignature");
	
	private final String value;
	
	FileTypeEnum(String value){
		this.value=value;
	}
	
	public String getValue() {
		return value;
	}
}
