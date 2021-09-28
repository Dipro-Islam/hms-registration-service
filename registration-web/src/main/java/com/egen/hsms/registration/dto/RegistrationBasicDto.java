package com.egen.hsms.registration.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Getter
@Setter
@ToString
public class RegistrationBasicDto {

    private String registrationDate;
    
    @NotNull
    @NotEmpty
    private String patientName;
    private String patientUid;
    @NotEmpty
    private String dob;
    @NotEmpty
    private Integer age;
    @NotEmpty
    private String gender;
    @NotEmpty
    private String bloodGroup;
    
    private String nationalId;

    private String maritalStatus;
    private String registrationType;

    private String regType;
    
    private Long serviceId;
    private String serviceName;

    
}
