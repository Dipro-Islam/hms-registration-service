package com.egen.hsms.registration.entity;

import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import com.egen.hsms.common.entity.Auditable;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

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

    @Column(name = "service_no_prefix")
    private String serviceNoPrefix;

    @Column(name = "service_number")
    private String serviceNumber;

    @Column(name = "ref_service_number")
    private String refServiceNumber;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "reg_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date regDate = new Date();

    @Column(name = "patient_name")
    private String patientName;
    
    @Column(name = "gender")
    private Double gender;
    
    @Column(name = "gender_txt")
    private String genderTxt;
    
    @Column(name = "marital_status")
    private Double maritalStatus;
    
    @Column(name = "marital_status_txt")
    private String maritalStatusTxt;
    
    @Column(name = "age_dd")
    private Integer ageDd;
    
    @Column(name = "age_mm")
    private Integer ageMm;
    
    @Column(name = "age_yy")
    private Integer ageYy;
    
    @Column(name = "age")
    private String age;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "dob")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dob;

    @Column(name = "blood_group")
    private String bloodGroup;
    
    @Column(name = "religion")
    private String religion;
    
    @Column(name = "father_name")
    private String fatherName;
    
    @Column(name = "mother_name")
    private String motherName;
    
    @Column(name = "spouse_name")
    private String spouseName;
    
    @Column(name = "passport_no")
    private String passportNo;
    
    @Column(name = "nationality")
    private String nationality;
    
    @Column(name = "national_id")
    private String nationalId;
    
    @Column(name = "eligibility_status")
    private Double eligibilityStatus;
    
    @Column(name = "service_category")
    private Double serviceCategory;
    
    @Column(name = "person_category")
    private Double personCategory;

    @Column(name = "rank_pk_no")
    private BigInteger rankPkNo;

    @Column(name = "corps")
    private BigInteger corps;
    
    @Column(name = "unit_pk_no")
    private BigInteger unitPkNo;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "joining_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date joiningDate;
    
    @Column(name = "patient_type")
    private Integer patientType;
    
    @Column(name = "phone_tnt")
    private String phoneTnt;
    
    @Column(name = "mobile1")
    private String mobile1;
    
    @Column(name = "mobile2")
    private String mobile2;
    
    @Column(name = "email")
    private String email;
    
    @Column(name = "nok_name")
    private String nokName;
    
    @Column(name = "nok_addr")
    private String nokAddr;
    
    @Column(name = "nok_relation_pk_no")
    private BigInteger nokRelationPkNo;
    
    @Column(name = "nok_relation")
    private String nokRelation;
    
    @Column(name = "nok_contact")
    private String nokContact;
    
    @Column(name = "identity_mark")
    private String identityMark;
    
    @Column(name = "medical_category")
    private String medicalCategory;
    
    @Column(name = "present_addr")
    private String presentAddr;
    
    @Column(name = "present_district")
    private String presentDistrict;
    
    @Column(name = "permanent_addr")
    private String permanentAddr;

    @Column(name = "present_district_lookup_list_pk_no")
    private Long presentDistrictId;
    
    @Column(name = "permanent_district")
    private String permanentDistrict;

    @Column(name = "present_upazila_lookup_list_pk_no")
    private Long presentUpazilaId;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "past_illness_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date pastIllnessDate;
    
    @Column(name = "past_illness_desc")
    private String pastIllnessDesc;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "expeted_retired_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date expectedRetiredDate;
    
    @Column(name = "extended_mm")
    private Integer extendedMm;
    
    @Column(name = "extended_yy")
    private Integer extendedYy;
    
    @Column(name = "patient_photo")
    private String patientPhoto;
    
    @Column(name = "level1_check")
    private Integer level1Check;
    
    @Column(name = "level2_check")
    private Integer level2Check;

    @Column(name = "pat_relation")
    private String patRelation;

    @Column(name = "region_pk_no")
    private BigInteger regionPkNo;

    @Column(name = "region_name")
    private String regionName;

    @Column(name = "sector_pk_no")
    private BigInteger sectorPkNo;

    @Column(name = "sector_name")
    private String sectorName;

    @Column(name = "deceased_ind")
    private Integer deceasedInd;

    @Column(name = "heights")
    private String heights;


    @Column(name = "height_mu")
    private String heightMu;

    @Column(name = "app_id")
    private String appId;

    @Column(name = "status")
    private Integer status;
    
}
