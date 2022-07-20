package co.egen.somch.registration.controller.request_dto;

import co.egen.somch.common.dto.registration_service.PatientRegInfoBasicDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PatientRegInfoAccountUpdateDto {
  private String id;
  private List<PatientRegInfoBasicDto> patientRegInfoBasicDtoList;
}
