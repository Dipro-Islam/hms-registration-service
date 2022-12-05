package co.egen.somch.registration.service.enums;

public enum PatientCategoryEnum {

  ALL("All"),
  IDENTIFIED("Identified"),
  JOHN_DOE("John Doe");

  private final String value;

  PatientCategoryEnum(String value) {
    this.value = value;
  }

  public String getValue() {
    return this.value;
  }
}
