package co.egen.somch.registration.entity;

import co.egen.somch.common.enums.registration_service.PatientRelationTypeEnum;
import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import co.egen.somch.common.enums.registration_service.RegistrationTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "reg_patient_reg_info", uniqueConstraints = {
  @UniqueConstraint(name = "uk_reg_patient_reg_info_patient_reg_id", columnNames = "patient_reg_id")
})
@NoArgsConstructor
@AllArgsConstructor
public class PatientRegInfo extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "patient_reg_id", nullable = false)
  private String patientRegId;

  @Column(name = "patient_name")
  private String patientName;

  @Column(name = "registration_date")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime registrationDate;

  @Column(name = "dob")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate dob;

  @Column(name = "age_in_day")
  private Integer ageInDay;

  @Column(name = "age_in_month")
  private Integer ageInMonth;

  @Column(name = "age_in_year")
  private Integer ageInYear;

  @Column(name = "gender_id")
  private String genderId; //lookup detail

  @Column(name = "gender_name")
  private String genderName;//lookup detail

  @Column(name = "blood_group_id")
  private String bloodGroupId;//lookup detail

  @Column(name = "blood_group_name")
  private String bloodGroupName;//lookup detail

  @Column(name = "marital_status_id")
  private String maritalStatusId;//lookup detail

  @Column(name = "marital_status_name")
  private String maritalStatusName;//lookup detail

  @Column(name = "govt_id_type", length = 120)
  private String govtIdType; //todo need to change to enum

  @Column(name = "patient_Type_Enum_Key", nullable = false)
  @Enumerated(EnumType.STRING)
  private PatientTypeEnum patientTypeEnumKey;

  @Column(name = "patient_Type_Enum_Value", nullable = false)
  private String patientTypeEnumValue;

  @Column(name = "registration_type_enum_key", nullable = false)
  @Enumerated(EnumType.STRING)
  private RegistrationTypeEnum registrationTypeEnumKey;

  @Column(name = "registration_type_enum_value", nullable = false)
  private String registrationTypeEnumValue;

  @Column(name = "patient_relation_type_enum_key", nullable = false)
  @Enumerated(EnumType.STRING)
  private PatientRelationTypeEnum patientRelationTypeEnumKey;

  @Column(name = "patient_relation_type_enum_value", nullable = false)
  private String patientRelationTypeEnumValue;

  @Column(name = "nationality_id")
  private String nationalityId;

  @Column(name = "nationality_name")
  private String nationalityName;

  @Column(name = "religion_id")
  private String religionId;

  @Column(name = "religion_name")
  private String religionName;

  @Column(name = "occupation_id")
  private String occupationId;

  @Column(name = "occupation_name")
  private String occupationName;

  @Column(name = "identity_mark")
  private String identityMark;

  @Column(name = "co_name")
  private String coName;

  @Column(name = "co_relationship_enum_key")
  @Enumerated(EnumType.STRING)
  private PatientRelationTypeEnum coRelationshipEnumKey;

  @Column(name = "co_relationship_enum_value")
  private String coRelationshipEnumValue;

  @Column(name = "co_phone_number")
  private String coPhoneNumber;

  @Column(name = "phone_number")
  private String phoneNumber;

  @Column(name = "email")
  private String email;

  @Column(name = "passport_no")
  private String passportNumber;

  @Column(name = "national_id")
  private String nationalId;

  @Column(name = "birth_certificate_no")
  private String birthCertificateNumber;

  @Column(name = "present_division")
  private String presentAddressDivision;

  @Column(name = "present_district")
  private String presentAddressDistrict;

  @Column(name = "present_upazila")
  private String presentAddressUpazila;

  @Column(name = "present_address")
  private String presentAddress;

  @Column(name = "present_division_id")
  private String presentDivisionId;

  @Column(name = "present_district_id")
  private String presentDistrictId;

  @Column(name = "present_upazila_id")
  private String presentUpazilaId;

  @Column(name = "permanent_division_id")
  private String permanentDivisionId;

  @Column(name = "permanent_district_id")
  private String permanentDistrictId;

  @Column(name = "permanent_upazila_id")
  private String permanentUpazilaId;

  @Column(name = "permanent_division")
  private String permanentAddressDivision;

  @Column(name = "permanent_district")
  private String permanentAddressDistrict;

  @Column(name = "permanent_upazila")
  private String permanentAddressUpazila;


  @Column(name = "permanent_address")
  private String permanentAddress;

  @Column(name = "emergency_contract_name")
  private String emergencyContractName;

  @Column(name = "emergency_contract_phone")
  private String emergencyContractPhoneNumber;

  @Column(name = "emergency_contract_relationship_enum_key")
  @Enumerated(EnumType.STRING)
  private PatientRelationTypeEnum emergencyContractRelationshipEnumKey;

  @Column(name = "emergency_contract_relationship_enum_value")
  private String emergencyContractRelationshipEnumValue;

  @Column(name = "emergency_contract_address")
  private String emergencyContractAddress;

  @Column(name = "profile_image_file_id")
  private String profileImageFileId;

  @Column(name = "reject_reason")
  private String rejectReason;
  
  @Column(name = "approve_reason")
  private String approveReason;
  
  @Column(name = "privileged_patient_approved")
  private Boolean privilegedPatientApproved;

  @Column(name = "is_completed")
  private Boolean isCompleted;
  
  @Column(name = "isJhonDoe")
  private Boolean isJhonDoe;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "patient_account_id", foreignKey = @ForeignKey(name = "fk_reg_patient_reg_info_patient_account_id"))
  private PatientAccount patientAccount;

  @Column(name = "patient_account_id", insertable = false, updatable = false)
  private String patientAccountId;
  
  @OneToMany(mappedBy = "patientRegInfo",fetch = FetchType.LAZY)
  private List<PatientRegDoc> patientRegDocList;

  public PatientRegInfo(String id) {
    this.id = id;
  }
}
