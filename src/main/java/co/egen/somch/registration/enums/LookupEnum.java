package co.egen.somch.registration.enums;

public enum LookupEnum {
	
	GENDER("gender"),
	BLOOD_GROUP("blood group"),
	MARITAL("marital status"),
	REG_TYPE("registration type"),
	PATIENT_TYPE("patient type"),
	EMPLOYEE_TYPE("employee type"),
	HR_TYPE("HR type"),
	NATIONALITY("nationality"),
	RELIGION("religion"),
	OCCUPATION("occupation"),
	RELATIONSHIP("relationship"),
	DIVISION("division"),
	DISTRICT("district"),
	UPAZILA("upazila"),
	THANA("thana"),
	FLOOR("floor"),
	SALUTATION("salutation"),
	JOB_TYPE("job type"),
	JOB_TITLE("job title"),

	CHIEF_COMPLAINT("chief complaint"),
	ADVICE("advice");

	private final String key;
	
	LookupEnum(String key){
		this.key=key;
	}
	
	public String getKey() {
		return key;
	}
	
}
