package com.egen.hsms.registration.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class RegistrationBasicDto {

    private String patientName;
    private String dob;
    private Integer age;
    private String gender;
    private String bloodGroup;
    private String nationalId;
    private String maritalStatus;
    private String regType;
    private String serviceUnitId;

}
