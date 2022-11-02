package co.egen.somch.registration.dto.projection;

import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;


@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class EmployeeWiseEmployeeProjection {

  private String employeeResourceAccessId;

  private String employeeId;
  private String employeeNcId;
  private String emailPersonal;
  private String contactNumber;
  private String fullName;
  private String firstName;
  private String lastName;
  private String fatherName;
  private String motherName;
  @Enumerated(EnumType.STRING)
  private EmployeeTypeEnum employeeTypeEnumKey;

  private String resourceEmployeeId;
  private String resourceEmployeeNcId;
  private String resourceEmailPersonal;
  private String resourceContactNumber;
  private String resourceFullName;
  private String resourceFirstName;
  private String resourceLastName;
  private String resourceFatherName;
  private String resourceMotherName;
  @Enumerated(EnumType.STRING)
  private EmployeeTypeEnum resourceEmployeeTypeEnumKey;

  private String resourceWiseAccessEnumKey;
  private String resourceWiseAccessEnumValue;

  @QueryProjection
  public EmployeeWiseEmployeeProjection(String employeeResourceAccessId, String employeeId, String employeeNcId, String emailPersonal,
                                        String contactNumber, String fullName, String firstName, String lastName, String fatherName,
                                        String motherName, EmployeeTypeEnum employeeTypeEnumKey, String resourceEmployeeId,
                                        String resourceEmployeeNcId, String resourceEmailPersonal, String resourceContactNumber,
                                        String resourceFullName, String resourceFirstName, String resourceLastName, String resourceFatherName,
                                        String resourceMotherName, EmployeeTypeEnum resourceEmployeeTypeEnumKey, String resourceWiseAccessEnumKey,
                                        String resourceWiseAccessEnumValue) {
    this.employeeResourceAccessId = employeeResourceAccessId;
    this.employeeId = employeeId;
    this.employeeNcId = employeeNcId;
    this.emailPersonal = emailPersonal;
    this.contactNumber = contactNumber;
    this.fullName = fullName;
    this.firstName = firstName;
    this.lastName = lastName;
    this.fatherName = fatherName;
    this.motherName = motherName;
    this.employeeTypeEnumKey = employeeTypeEnumKey;
    this.resourceEmployeeId = resourceEmployeeId;
    this.resourceEmployeeNcId = resourceEmployeeNcId;
    this.resourceEmailPersonal = resourceEmailPersonal;
    this.resourceContactNumber = resourceContactNumber;
    this.resourceFullName = resourceFullName;
    this.resourceFirstName = resourceFirstName;
    this.resourceLastName = resourceLastName;
    this.resourceFatherName = resourceFatherName;
    this.resourceMotherName = resourceMotherName;
    this.resourceEmployeeTypeEnumKey = resourceEmployeeTypeEnumKey;
    this.resourceWiseAccessEnumKey = resourceWiseAccessEnumKey;
    this.resourceWiseAccessEnumValue = resourceWiseAccessEnumValue;
  }

  @QueryProjection
  public EmployeeWiseEmployeeProjection(String employeeResourceAccessId, String resourceEmployeeId,
                                        String resourceEmployeeNcId, String resourceEmailPersonal, String resourceContactNumber,
                                        String resourceFullName, String resourceFirstName, String resourceLastName, String resourceFatherName,
                                        String resourceMotherName, EmployeeTypeEnum resourceEmployeeTypeEnumKey, String resourceWiseAccessEnumKey,
                                        String resourceWiseAccessEnumValue) {
    this.employeeResourceAccessId = employeeResourceAccessId;
    this.resourceEmployeeId = resourceEmployeeId;
    this.resourceEmployeeNcId = resourceEmployeeNcId;
    this.resourceEmailPersonal = resourceEmailPersonal;
    this.resourceContactNumber = resourceContactNumber;
    this.resourceFullName = resourceFullName;
    this.resourceFirstName = resourceFirstName;
    this.resourceLastName = resourceLastName;
    this.resourceFatherName = resourceFatherName;
    this.resourceMotherName = resourceMotherName;
    this.resourceEmployeeTypeEnumKey = resourceEmployeeTypeEnumKey;
    this.resourceWiseAccessEnumKey = resourceWiseAccessEnumKey;
    this.resourceWiseAccessEnumValue = resourceWiseAccessEnumValue;
  }
}
