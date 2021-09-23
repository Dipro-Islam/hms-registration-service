package com.egen.hsms.registration.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class RegistrationContactDto {

    private String phoneNumber;
    private String email;
    private String passportNo;
    private String presentDivisionId;
    private Long presentDistrictId;
    private Long presentUpazilaId;
    private Long presentThanaId;
    private String presentAddr;

    private String permanentDivisionId;
    private String permanentDistrictId;
    private String permanentUpazilaId;
    private String permanentThanaId;
    private String passportNumber;
    
    private String presentAddressDivision;
    private String presentAddressDistrict;
    private String presentAddressUpazila;
    private String presentAddressThana;
    private String presentAddress;

    private String permanentAddressDivision;
    private String permanentAddressDistrict;
    private String permanentAddressUpazila;
    private String permanentAddressThana;
    private String permanentAddress;
}
