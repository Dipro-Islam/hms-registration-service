package com.egen.hsms.registration.dto;

import lombok.*;

import java.math.BigInteger;

@Getter
@Setter
@EqualsAndHashCode
@ToString
@Builder
public class RegistrationDto {

    private Long id;
    private String registrationUid;
    private RegistrationBasicDto registrationBasicDto;
    private RegistrationOtherDto registrationOtherDto;
    private RegistrationCoDto registrationCoDto;
    private RegistrationContactDto registrationContactDto;
    private RegistrationEmergencyContactDto registrationEmergencyContactDto;
    private Integer status;
}
