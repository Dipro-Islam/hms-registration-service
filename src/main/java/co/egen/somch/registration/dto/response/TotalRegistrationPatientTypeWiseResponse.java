package co.egen.somch.registration.dto.response;

import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class TotalRegistrationPatientTypeWiseResponse {
  private LocalDate startDate;
  private String startDateFormatted;
  private LocalDate endDate;
  private String endDateFormatted;
  private PatientTypeEnum patientTypeEnumKey;
  private String patientTypeEnumValue;
  private Integer totalRegistration;
}
