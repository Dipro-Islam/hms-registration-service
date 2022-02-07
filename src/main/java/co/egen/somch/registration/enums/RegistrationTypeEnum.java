package co.egen.somch.registration.enums;

public enum RegistrationTypeEnum {
	
	WALKIN("walk-in"),
	KIOSK("kiosk"),
	ONLINE("online"),
	MOBILE("mobile"),
	EMERGENCY("emergency"),
	FREE("free/privilege"),
	LABOR("laborRoom"),
	DEATH("death");
	
	private final String value;
	
	RegistrationTypeEnum(String value){
		this.value=value;
	}
	
	public String getValue() {
		return value;
	}
}
