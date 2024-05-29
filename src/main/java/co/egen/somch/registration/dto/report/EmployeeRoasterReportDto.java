package co.egen.somch.registration.dto.report;

import co.egen.somch.common.dto.registration_service.EmployeeRoasterDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class EmployeeRoasterReportDto extends EmployeeRoasterDto {
  private String contactNumber;
  private String fromTimeFormat;
  private String toTimeFormat;
}
