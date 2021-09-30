package com.egen.hsms.common.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;

@Getter
@Setter
@ToString
public class PersonDto {

    private Long id;
    private String personUid;
    private String salutation;
    @NotEmpty
    private String fullName;
    private String fatherName;
    private String motherName;
    private String spouseName;
    private String genderTxt;
    private String maritalTxt;
    private String dob;
    private Integer serviceUnitId;
    private String joinDate;
    private Long jobTitleId;
    private String jobType;
    private String bloodGroup;
    private String religion;
    private String phoneHome;
    private String phoneMobile;
    private String phoneOffice;
    private String nationality;
    
    private String presentAddress1;
    private String presentAddressDist;
    private String permanentAddress1;
    private String permanentAddressDistrict;
    
    private Double ipdConsultationFee;
    private Double degree1;
    private Double degree2;
    private Double degree3;
    private Double degree4;
   
    private Double emailPersonal;
    private Double emailOfficial;
    private String placeOfBirth;
    private String cardNo;
    
    private Integer status;
}
