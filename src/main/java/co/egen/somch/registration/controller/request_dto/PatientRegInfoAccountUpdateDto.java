package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.dto.registration_service.PatientRegInfoBasicDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PatientRegInfoAccountUpdateDto {
  private String id;
  private List<PatientRegInfoBasicDto> patientRegInfoBasicDtoList;
}
