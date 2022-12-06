package co.egen.somch.registration.dto.report;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmergencyPatientRegInfoReportDto {

  private LocalDate registrationDate;
  private String registrationFormattedDate;
  private String patientCategory;
  private String patientRegId;
  private String patientName;
  private String genderName;
  private String age;
  private String phoneNumber;
  private String patientType;
  private String status;

}
