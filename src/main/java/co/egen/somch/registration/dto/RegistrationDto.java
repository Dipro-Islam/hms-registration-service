package co.egen.somch.registration.dto;

import lombok.*;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@Getter
@Setter
@EqualsAndHashCode
@ToString
@Builder
public class RegistrationDto {

    private String id;
    @Valid
    @NotNull
    private RegistrationBasicDto registrationBasicDto;
    private RegistrationOtherDto registrationOtherDto;
    private RegistrationCoDto registrationCoDto;
    private RegistrationContactDto registrationContactDto;
    private RegistrationEmergencyContactDto registrationEmergencyContactDto;
    private Boolean enabled;
    

}
