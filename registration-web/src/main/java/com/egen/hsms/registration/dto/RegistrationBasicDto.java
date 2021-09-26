package com.egen.hsms.registration.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;

@Getter
@Setter
@ToString
public class RegistrationBasicDto {

    private String registrationDate;
    
    @NotEmpty
    private String patientName;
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
