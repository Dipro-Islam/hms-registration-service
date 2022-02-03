package co.egen.somch.registration.enums;

public enum RegistrationTypeEnum {
	
	WALKIN("walkin"),
	KIOSK("kiosk"),
	ONLINE("online"),
	MOBILE("mobile"),
	EMERGENCY("emergency"),
	FREE("free/privilege"),
	LABOR("laborRoom"),
	DEATH("death");
	
	private final String key;
	
	RegistrationTypeEnum(String key){
		this.key=key;
	}
	
	public String getKey() {
		return key;
	}
}
