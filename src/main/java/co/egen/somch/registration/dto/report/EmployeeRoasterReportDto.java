package co.egen.somch.registration.dto.report;

import co.egen.somch.common.enums.registration_service.HrShiftEnum;
import lombok.*;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeRoasterReportDto {
  private String wardName;
  private String fromTimeFormat;
  private String toTimeFormat;
  @Enumerated(EnumType.STRING)
  private HrShiftEnum hrShiftEnumKey;
  private String HrShiftEnumValue;
  private List<EmployeeRoasterDetailReportDto> employeeRoasterDetailReportDtoList;
}
