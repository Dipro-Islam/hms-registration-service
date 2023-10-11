package co.egen.somch.registration.dto.projection;

import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import javax.persistence.Column;

@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class EmployeeDepartmentProjection {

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

  private String departmentId;
  private String departmentName;

  private Boolean opd;
  private Boolean ipd;
  private Boolean dental;
  private Boolean eye;
  private Boolean emergency;
  private Boolean therapy;
  private Boolean radiology;
  private Boolean pathology;
  private Boolean laboratory;
  private Boolean bloodBank;
  private Boolean ot;
  private Boolean icu;

  private Boolean gynecology;
  private Boolean telemedicine;
  private Boolean other;


  private Boolean defaultFlag;  // from department entity

  private String resourceWiseAccessEnumKey;
  private String resourceWiseAccessEnumValue;
  private Boolean isDefault;

  @QueryProjection

  public EmployeeDepartmentProjection(String employeeResourceAccessId, String employeeId, String employeeNcId, String emailPersonal, String contactNumber, String fullName, String firstName, String lastName, String fatherName, String motherName, String departmentId, String departmentName, Boolean opd, Boolean ipd, Boolean dental, Boolean eye, Boolean emergency, Boolean therapy, Boolean radiology, Boolean pathology, Boolean laboratory, Boolean bloodBank, Boolean ot, Boolean icu, Boolean gynecology, Boolean telemedicine, Boolean other, Boolean defaultFlag, String resourceWiseAccessEnumKey, String resourceWiseAccessEnumValue, Boolean isDefault) {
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
    this.departmentId = departmentId;
    this.departmentName = departmentName;
    this.opd = opd;
    this.ipd = ipd;
    this.dental = dental;
    this.eye = eye;
    this.emergency = emergency;
    this.therapy = therapy;
    this.radiology = radiology;
    this.pathology = pathology;
    this.laboratory = laboratory;
    this.bloodBank = bloodBank;
    this.ot = ot;
    this.icu = icu;
    this.gynecology = gynecology;
    this.telemedicine = telemedicine;
    this.other = other;
    this.defaultFlag = defaultFlag;
    this.resourceWiseAccessEnumKey = resourceWiseAccessEnumKey;
    this.resourceWiseAccessEnumValue = resourceWiseAccessEnumValue;
    this.isDefault = isDefault;
  }
}
