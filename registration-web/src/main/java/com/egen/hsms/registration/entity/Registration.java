package com.egen.hsms.registration.entity;

import com.egen.hsms.common.entity.Auditable;
import com.egen.hsms.common.entity.User;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;
import java.math.BigInteger;
import java.util.Date;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "ram_registration")
@ToString
public class Registration extends Auditable<String> {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "patient_pk_no")
    private Long id;
    
    @Column(name = "patient_uid")
    private String patientUid;

    @Column(name = "service_id")
    private Long serviceId;

    @Column(name = "service_name")
    private String serviceName;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "reg_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date regDate;

    @Column(name = "patient_name")
    private String patientName;
    
    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "dob")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dob;
    
    @Column(name = "age_yy")
    private Integer age;
    
    @Column(name = "gender_txt")
    private String gender;
    
    @Column(name = "blood_group")
    private String bloodGroup;
    
    @Column(name = "national_id")
    private String nationalId;
    
    @Column(name = "marital_status_txt")
    private String maritalStatus;
    
    @Column(name = "reg_type")
    private String regType;
    
    @Column(name = "nationality")
    private String nationality;
    
    @Column(name = "religion")
    private String religion;
    
    @Column(name = "occupation")
    private String occupation;
    
    @Column(name = "identity_mark")
    private String identityMark;
    
    @Column(name = "co_name")
    private String coName;
    
    @Column(name = "co_relationship")
    private String coRelationship;
    
    @Column(name = "patient_photo")
    private String patientPhoto;
    
    @Column(name = "mobile1")
    private String phoneNumber;
    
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

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "past_illness_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date pastIllnessDate;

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
    
    @Column(name = "service_category")
    private Double serviceCategory;
    
    @Column(name = "profile_image_file_id")
    private BigInteger profileImageFileId;


}
