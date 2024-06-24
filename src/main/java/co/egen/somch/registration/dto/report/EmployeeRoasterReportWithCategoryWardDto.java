package co.egen.somch.registration.dto.report;

import co.egen.somch.common.enums.registration_service.HrShiftEnum;
import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeRoasterReportWithCategoryWardDto {
//  private HrShiftEnum hrShiftEnumKey;
//  private String hrShiftEnumValue;
//  private String hrShiftEnumValueBn;
//  private String fromTimeFormat;
//  private String toTimeFormat;
//  private String employeeId;
  private String employeeNameMorning;
  private String employeeNameEvening;
  private String employeeNameNight;
  private String designation;
  private String wardName;
//  private String mobileNumber;
  private String workingAreaName;
  private String numberOfPersonWithDesignation;
}
