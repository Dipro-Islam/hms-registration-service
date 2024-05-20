package co.egen.somch.registration.dto;

import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PatientTypeWiseRegistrationCountDto {

  private PatientTypeEnum patientTypeEnumKey;
  private String patientTypeEnumValue;
  private Long totalRegistrationCount;

}
