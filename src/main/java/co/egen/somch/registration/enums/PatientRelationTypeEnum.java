package co.egen.somch.registration.enums;

public enum PatientRelationTypeEnum {

	SELF("Self"),
	FATHER("Father"),
	MOTHER("Mother"),
	BROTHER("Brother"),
	SISTER("Sister"),
	SON("Son"),
	DAUGHTER("Daughter"),
	HUSBAND("Husband"),
  WIFE("Wife"),
  COUSIN("Cousin"),
  UNCLE("Uncle"),
  AUNT("Aunt"),
  NEPHEW("Nephew"),
  NIECE("Niece"),
  GRANDFATHER("Grand father"),
  GRANDMOTHER("Grand mother"),
  GRANDSON("Grand son"),
  GRANDDAUGHTER("Grand daughter"),
  FATHER_IN_LAW("Father in law"),
  MOTHER_IN_LAW("Mother in law"),
  BROTHER_IN_LAW("Brother in law"),
  FRIEND("Friend"),
  OTHER("Other");

	private final String value;

	PatientRelationTypeEnum(String value){
		this.value=value;
	}
	
	public String getValue() {
		return value;
	}
}
