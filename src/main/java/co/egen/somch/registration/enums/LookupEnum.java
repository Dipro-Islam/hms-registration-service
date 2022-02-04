package co.egen.somch.registration.enums;

public enum LookupEnum {
	
	GENDER("GENDER","gender"),
	BLOOD_GROUP("BLOOD_GROUP","blood group"),
	MARITAL("MARITAL","marital status"),
	REG_TYPE("REG_TYPE","registration type"),
	PATIENT_TYPE("PATIENT_TYPE","patient type"),
	EMPLOYEE_TYPE("EMPLOYEE_TYPE","employee type"),
	HR_TYPE("HR_TYPE","HR type"),
	NATIONALITY("NATIONALITY","nationality"),
	RELIGION("RELIGION","religion"),
	OCCUPATION("OCCUPATION","occupation"),
	RELATIONSHIP("","relationship"),
	DIVISION("DIVISION","division"),
	DISTRICT("DISTRICT","district"),
	UPAZILA("UPAZILA","upazila"),
	THANA("THANA","thana"),
	FLOOR("FLOOR","floor"),
	SALUTATION("SALUTATION","salutation"),
	JOB_TYPE("JOB_TYPE","job type"),
	JOB_TITLE("JOB_TITLE","job title"),

	CHIEF_COMPLAINT("CHIEF_COMPLAINT","chief complaint"),
	ADVICE("ADVICE","advice");

	private final String key;
	private final String value;
	
	LookupEnum(String key, String value){
		this.key=key;
		this.value=value;
	}
	
	public String getKey() {
		return key;
	}
	
	public String getValue() {
		return value;
	}
	
	public static LookupEnum getEnum(String key) {
		for (LookupEnum item : LookupEnum.values()) {
			if (item.getKey().equals(key)) {
				return item;
			}
		}
		return null;
	}
	
	public static boolean isValidKey(String key) {
		for (LookupEnum item : LookupEnum.values()) {
			if (item.getKey().equals(key)) {
				return true;
			}
		}
		return false;
	}
	
}
