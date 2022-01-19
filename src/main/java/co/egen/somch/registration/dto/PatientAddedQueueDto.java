package co.egen.somch.registration.dto;

import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ToString
public class PatientAddedQueueDto {

    @NotBlank
    private String patientUid;
    @NotNull
    private Long departmentId;
    @NotBlank
    private String appointmentDate;
    @NotNull
    private Long roomId;
    @NotBlank
    private String age;


}
