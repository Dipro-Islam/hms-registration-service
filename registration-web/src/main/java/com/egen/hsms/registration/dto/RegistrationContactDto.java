package com.egen.hsms.registration.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class RegistrationContactDto {

    private String phoneTnt;
    private String mobile1;
    private String mobile2;
    private String email;
    private String passportNo;
    private String presentDivisionId;
    private String presentDistrictId;
    private String presentUpazilaId;
    private String presentThanaId;
    private String presentAddr;

    private String permanentAddr;
    private String permanentDivisionId;
    private String permanentDistrictId;
    private String permanentUpazilaId;
    private String permanentThanaId;
}
