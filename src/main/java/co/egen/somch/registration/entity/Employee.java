package co.egen.somch.registration.entity;

import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.models.auth.In;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "reg_employee")
@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class Employee extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "employee_nc_id")
  private String employeeNcId;

  @Column(name = "dghs_code")
  private String dghsCode;

  @Column(name = "dghs_id")
  private Integer dghsId;
  
  @Column(name = "username")
  private String username;

  @Column(name = "password")
  private String password;

  @Column(name = "dghs_url")
  private String dghsUrl;

  @Column(name = "email_personal")
  private String emailPersonal;

  @Column(name = "email_official")
  private String emailOfficial;

  @Column(name = "system_admin_flag")
  private Boolean systemAdminFlag = false;

  @Column(name = "designation")
  private String designation;

  @Column(name = "dghs_designation_id")
  private Integer dghsDesignationId;

  @Column(name = "dghs_designation_name")
  private String dghsDesignationName;

  @Column(name = "salutation")
  private String salutation;
  
  @Column(name = "full_name")
  private String fullName;
  
  @Column(name = "first_name")
  private String firstName;
  
  @Column(name = "last_name")
  private String lastName;
  
  @Column(name = "job_title_id")
  private String jobTitleId;
  
  @Column(name = "job_title_name")
  private String jobTitleName;
  
  @Column(name = "job_type_id")
  private String jobTypeId;
  
  @Column(name = "job_type_name")
  private String jobTypeName;
  
  @Column(name = "father_name")
  private String fatherName;
  
  @Column(name = "mother_name")
  private String motherName;
  
  @Column(name = "spouse_name")
  private String spouseName;
  
  @Column(name = "gender_name")
  private String genderName;
  
  @Column(name = "gender_id")
  private String genderId;
  
  @Column(name = "marital_status")
  private String maritalStatus;
  
  @Column(name = "marital_status_id")
  private String maritalStatusId;
  
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  @Column(name = "dob")
  private LocalDate dob;
  
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  @Column(name = "join_date")
  private LocalDate joinDate;
  
  @Column(name = "place_of_birth")
  private String placeOfBirth;
  
  @Column(name = "contact_number")
  private String contactNumber;

  //other
  @Column(name = "religion")
  private String religion;
  
  @Column(name = "religion_id")
  private String religionId;
  
  @Column(name = "blood_group")
  private String bloodGroup;
  
  @Column(name = "blood_group_id")
  private String bloodGroupId;
  
  @Column(name = "nationality")
  private String nationality;

  @Column(name = "employee_type_enum_key", length = 40)
  @Enumerated(EnumType.STRING)
  private EmployeeTypeEnum employeeTypeEnumKey;

  @Column(name = "employee_type_enum_value", length = 50)
  private String employeeTypeEnumValue;

  @Column(name = "card_no")
  private String cardNo;
  
  @Column(name = "opd_consultation_fee")
  private Double opdConsultationFee;
  
  @Column(name = "ipd_consultation_fee")
  private Double ipdConsultationFee;
  
  @Column(name = "degree1")
  private String degree1;
  
  @Column(name = "degree2")
  private String degree2;
  
  @Column(name = "degree3")
  private String degree3;
  
  @Column(name = "degree4")
  private String degree4;

  @Column(name = "national_id")
  private String nationalId;
  
  @Column(name = "tin_no")
  private String tinNo;

  @Column(name = "driving_licence_no")
  private String drivingLicenceNo;
  
  @Column(name = "passport_no")
  private String passportNo;
  
  @Column(name = "reporting_to")
  private String reportingTo;
  
  @Column(name = "phone_home")
  private String phoneHome;
  
  @Column(name = "phone_office")
  private String phoneOffice;
  
  //address
  @Column(name = "present_cof_address")
  private String presentCareOfAddress;
  
  @Column(name = "present_address_1")
  private String presentAddress1;

  @Column(name = "present_address_2")
  private String presentAddress2;

  @Column(name = "present_address_3")
  private String presentAddress3;
  
  @Column(name = "present_post")
  private String presentAddressPost;
  
  @Column(name = "present_country_id")
  private String presentCountryId;
  
  @Column(name = "present_division_id")
  private String presentDivisionId;
  
  @Column(name = "present_district_id")
  private String presentDistrictId;
  
  @Column(name = "present_upazila_id")
  private String presentUpazilaId;
  
  @Column(name = "present_country")
  private String presentAddressCountry;
  
  @Column(name = "present_division")
  private String presentAddressDivision;
  
  @Column(name = "present_district")
  private String presentAddressDistrict;
  
  @Column(name = "present_upazila")
  private String presentAddressUpazila;

  @Column(name = "permanent_address_1")
  private String permanentAddress1;

  @Column(name = "permanent_address_2")
  private String permanentAddress2;

  @Column(name = "permanent_address_3")
  private String permanentAddress3;
  
  @Column(name = "permanent_post")
  private String permanentAddressPost;
  
  @Column(name = "permanent_country_id")
  private String permanentCountryId;
  
  @Column(name = "permanent_division_id")
  private String permanentDivisionId;
  
  @Column(name = "permanent_district_id")
  private String permanentDistrictId;
  
  @Column(name = "permanent_upazila_id")
  private String permanentUpazilaId;
  
  @Column(name = "permanent_country")
  private String permanentAddressCountry;
  
  @Column(name = "permanent_division")
  private String permanentAddressDivision;
  
  @Column(name = "permanent_district")
  private String permanentAddressDistrict;
  
  @Column(name = "permanent_upazila")
  private String permanentAddressUpazila;
  
  @Column(name = "profile_image_file_id")
  private String profileImageFileId;
  
  @Column(name = "signature_file_id")
  private String signatureFileId;
  
  @Column(name = "forget_password_code")
  private String forgetPasswordCode;
  
  @Column(name = "forget_password_code_generated_time")
  private LocalDateTime forgetPasswordCodeGeneratedTime;

  @Column(name = "signatory", length = 5000)
  private String signatory;

  @Column(name = "specialities", length = 5000)
  private String specialityList;

  @Column(name = "educations", length = 5000)
  private String educationList;

  @Column(name = "organization_reference")
  private String organizationReference;

  @Column(name = "organization_display")
  private String organizationDisplay;

  @Column(name = "organization_code")
  private String organizationCode;

  @Column(name = "organization_latitude")
  private String organizationLatitude;

  @Column(name = "organization_longitude")
  private String organizationLongitude;

  @Column(name = "organization_division_id")
  private Integer organizationDivisionId;

  @Column(name = "organization_division_name")
  private String organizationDivisionName;

  @Column(name = "organization_district_id")
  private Integer organizationDistrictId;

  @Column(name = "organization_district_name")
  private String organizationDistrictName;

  @Column(name = "organization_upazila_id")
  private Integer organizationUpazilaId;

  @Column(name = "organization_upazila_name")
  private String organizationUpazilaName;

  @Column(name = "dghs_address")
  private String dghsAddress;

  @Column(name = "freedomFighter")
  private String freedomFighter;

  @Column(name = "qualification")
  private String qualification;

  @Column(name = "tribial")
  private String tribial;

  @Column(name = "category")
  private String category;

  @Column(name = "discipline")
  private String discipline;

  @Column(name = "department")
  private String department;

  @Column(name = "attendanceid")
  private String attendanceid;

  @Column(name = "professional_discipline")
  private String professionalDiscipline;

  @Column(name = "designation_bd_professional_category")
  private String designationBdProfessionalCategory;

  @Column(name = "designation_discipline")
  private String designationDiscipline;

  @Column(name = "machineid")
  private String machineid;

  @Column(name = "dghs_active")
  private Integer dghsActive;

  public Employee(String id) {
    this.id = id;
  }

  @OneToMany(mappedBy = "employee", fetch = FetchType.LAZY)
  private List<EmployeeRole> employeeRoleList;

  @OneToMany(mappedBy = "employee", fetch = FetchType.LAZY)
  private List<EmployeeDepartment> employeeDepartmentList;



}
