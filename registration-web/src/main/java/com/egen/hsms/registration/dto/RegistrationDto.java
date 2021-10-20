package com.egen.hsms.registration.dto;

import lombok.*;

import javax.persistence.Column;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.math.BigInteger;

@Getter
@Setter
@EqualsAndHashCode
@ToString
@Builder
public class RegistrationDto {

    private Long id;
    @Valid
    @NotNull
    private RegistrationBasicDto registrationBasicDto;
    private RegistrationOtherDto registrationOtherDto;
    private RegistrationCoDto registrationCoDto;
    private RegistrationContactDto registrationContactDto;
    private RegistrationEmergencyContactDto registrationEmergencyContactDto;
    private Integer status;
    

}
