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
