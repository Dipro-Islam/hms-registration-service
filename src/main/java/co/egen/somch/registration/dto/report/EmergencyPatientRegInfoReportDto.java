package co.egen.somch.registration.dto.report;

import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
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
  private PatientTypeEnum patientTypeEnumKey;
  private String patientRegId;
  private String patientName;
  private String genderName;
  private String age;
  private String phoneNumber;
  private String patientType;
  private Boolean privilegedPatientApproved;
  private String status;

}
