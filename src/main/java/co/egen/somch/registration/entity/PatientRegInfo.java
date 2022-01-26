package co.egen.somch.registration.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "reg_patient_reg_info")
@ToString
public class PatientRegInfo extends Auditable {
    
    @Id
    @GeneratedValue(generator="uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;
    
    @Column(name = "patientRegId")
    private String patientRegId;
    
    @Column(name = "patient_name")
    private String patientName;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "dob")
    private LocalDate dob;
    
    @Column(name = "age")
    private Integer age;
    
    @Column(name = "gender_id")
    private String genderId;
    
    @Column(name = "gender_name")
    private String genderName;
    
    @Column(name = "blood_group_id")
    private String bloodGroupId;
    
    @Column(name = "blood_group_name")
    private String bloodGroupName;
    
    @Column(name = "national_id")
    private String nationalId;
    
    @Column(name = "marital_status_id")
    private String maritalStatusId;
    
    @Column(name = "marital_status_name")
    private String maritalStatusName;
    
    @Column(name = "registration_type")
    private String registrationType;
    
    @Column(name = "phone_number")
    private String phoneNumber;
    
    @Column(name = "nationality_id")
    private String nationalityId;
    
    @Column(name = "nationality_name")
    private String nationalityName;
    
    @Column(name = "religion_id")
    private String religionId;
    
    @Column(name = "religion_name")
    private String religionName;
    
    @Column(name = "occupation")
    private String occupation;
    
    @Column(name = "identity_mark")
    private String identityMark;
    
    @Column(name = "co_name")
    private String coName;
    
    @Column(name = "co_relationship")
    private String coRelationship;
    
    
    @Column(name = "email")
    private String email;
    
    @Column(name = "passport_no")
    private String passportNumber;
    
    @Column(name = "present_division")
    private String presentAddressDivision;
    
    @Column(name = "present_district")
    private String presentAddressDistrict;
    
    @Column(name = "present_upazila")
    private String presentAddressUpazila;
    
    @Column(name = "present_thana")
    private String presentAddressThana;
    
    @Column(name = "present_addr")
    private String presentAddress;
    
    @Column(name = "present_division_lookup_list_pk_no")
    private Long presentDivisionId;
    
    @Column(name = "present_district_lookup_list_pk_no")
    private Long presentDistrictId;
    
    @Column(name = "present_upazila_lookup_list_pk_no")
    private Long presentUpazilaId;
    
    @Column(name = "permanent_division_lookup_list_pk_no")
    private Long permanentDivisionId;
    
    @Column(name = "permanent_district_lookup_list_pk_no")
    private Long permanentDistrictId;
    
    @Column(name = "permanent_upazila_lookup_list_pk_no")
    private Long permanentUpazilaId;
    
    @Column(name = "permanent_division")
    private String permanentAddressDivision;
    
    @Column(name = "permanent_district")
    private String permanentAddressDistrict;
    
    @Column(name = "permanent_upazila")
    private String permanentAddressUpazila;
    
    @Column(name = "permanent_thana")
    private String permanentAddressThana;
    
    @Column(name = "permanent_addr")
    private String permanentAddress;
    
    @Column(name = "emergency_contract_name")
    private String emergencyContractName;
    
    @Column(name = "emergency_contract_phone")
    private String emergencyContractPhoneNumber;
    
    @Column(name = "emergency_contract_relationship")
    private String emergencyContractRelationship;
    
    @Column(name = "emergency_contract_address")
    private String emergencyContractAddress;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id")
    private Patient patient;
}
