package co.egen.somch.registration.dto;

import lombok.*;
import lombok.experimental.Accessors;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@ToString
@Accessors(chain = true)
public class PatientRegInfoDto {

    private String id;
    @Valid
    @NotNull
    private PatientRegInfoBasicDto patientRegInfoBasicDto;
    private PatientRegInfoOtherDto patientRegInfoOtherDto;
    private PatientRegInfoCoDto patientRegInfoCoDto;
    private PatientRegInfoContactDto patientRegInfoContactDto;
    private PatientRegInfoEmergencyContactDto patientRegInfoEmergencyContactDto;
    private Boolean enabled;
    
}
