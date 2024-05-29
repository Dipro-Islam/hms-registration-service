package co.egen.somch.registration.controller.request_dto;

import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PatientRegInfoReportDto {
    private String patientName;
    private String patientRegId;
    private String dghsHealthId;
    private String bloodGroupName;
    private String genderName;
    private String dob;
}
