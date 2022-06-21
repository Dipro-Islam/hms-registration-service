package co.egen.somch.registration.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@Builder
public class PatientRegInfoDto {

    private String id;
    @Valid
    @NotNull
    private PatientRegInfoBasicDto patientRegInfoBasicDto;
    private PatientRegInfoOtherDto patientRegInfoOtherDto;
    private PatientRegInfoCoDto patientRegInfoCoDto;
    private PatientRegInfoContactDto patientRegInfoContactDto;
    private PatientRegInfoEmergencyContactDto patientRegInfoEmergencyContactDto;
    private List<PatientRegDocDto> patientRegDocDtoList;
    private Boolean enabled;
    private String patientAccountId;
    private PatientAccountDto patientAccountDto;
    private Boolean isCompleted;

}
