package co.egen.somch.registration.enums;


public enum EmployeeTypeEnum {

	ADMIN("Admin"),
	RECEPTIONIST("Receptionist"),
	DOCTOR("Doctor"),
	NURSE("Nurse"),
	BILLING_OFFICER("Billing officer");

	private final String value;

	EmployeeTypeEnum(String value){
		this.value=value;
	}

	public String getValue() {
		return value;
	}



/*	public static EmployeeTypeEnum getEnum(String key) {
		for (EmployeeTypeEnum item : EmployeeTypeEnum.values()) {
			if (item.getKey().equals(key)) {
				return item;
			}
		}
		return null;
	}

	public static boolean isValidKey(String key) {
		for (EmployeeTypeEnum item : EmployeeTypeEnum.values()) {
			if (item.getKey().equals(key)) {
				return true;
			}
		}
		return false;
	}*/

}
