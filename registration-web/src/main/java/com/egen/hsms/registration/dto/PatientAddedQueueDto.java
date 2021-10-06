package com.egen.hsms.registration.dto;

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
    private Long serviceUnitId;
    @NotBlank
    private String appointmentDate;
    @NotNull
    private Long roomId;
    @NotBlank
    private String age;


}
