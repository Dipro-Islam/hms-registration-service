package com.egen.hsms.registration.dto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigInteger;

@Getter
@Setter
@EqualsAndHashCode
@ToString
public class RegistrationDto {

    private Long id;
    private String patientUid;
    private String serviceNoPrefix;
    private String serviceNumber;
    private String refServiceNumber;
    private String patientName;
    private Double gender;
    private String genderTxt;
    private Double maritalStatus;
    private String maritalStatusTxt;
    private Integer ageDd;
    private Integer ageMm;
    private Integer ageYy;
    private String age;
    private String dob;
    private String bloodGroup;
    private String religion;
    private String fatherName;
    private String motherName;
    private String spouseName;
    private String passportNo;
    private String nationality;
    private String nationalId;
    private Double eligibilityStatus;
    private Double serviceCategory;
    private Double personCategory;
    private BigInteger rankPkNo;
    private BigInteger corps;
    private BigInteger unitPkNo;
    private String joiningDate;
    private Integer patientType;
    private String phoneTnt;
    private String mobile1;
    private String mobile2;
    private String email;
    private String nokName;
    private String nokAddr;
    private BigInteger nokRelationPkNo;
    private String nokRelation;
    private String nokContact;
    private String identityMark;
    private String medicalCategory;
    private String presentAddr;
    private String presentDistrict;
    private String permanentAddr;
    private String permanentDistrict;
    private String pastIllnessDate;
    private String pastIllnessDesc;
    private String expectedRetiredDate;
    private Integer extendedMm;
    private Integer extendedYy;
    private String patientPhoto;
    private Integer level1Check;
    private Integer level2Check;
    private String patRelation;
    private BigInteger regionPkNo;
    private String regionName;
    private BigInteger sectorPkNo;
    private String sectorName;
    private Integer deceasedInd;
    private String heights;
    private String heightMu;
    private String appId;
    private Integer status;
}
