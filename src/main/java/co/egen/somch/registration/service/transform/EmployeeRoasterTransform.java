package co.egen.somch.registration.service.transform;

import co.egen.somch.common.enums.registration_service.HrShiftEnum;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.registration.dto.report.EmployeeRoasterReportDto;
import co.egen.somch.registration.entity.EmployeeRoaster;

public class EmployeeRoasterTransform {

  public static EmployeeRoasterReportDto toEmployeeRoasterReportDto(EmployeeRoaster employeeRoaster) {
    var reportDto = new EmployeeRoasterReportDto();
    reportDto.setHrShiftEnumKey(employeeRoaster.getHrShiftEnumKey());
    reportDto.setHrShiftEnumValue(employeeRoaster.getHrShiftEnumValue());
    reportDto.setHrShiftEnumValueBn(HrShiftEnum.getValueBn(employeeRoaster.getHrShiftEnumKey()));
    reportDto.setFromTimeFormat(DateUtility.formatTime(employeeRoaster.getHrShift().getFromTime()));
    reportDto.setToTimeFormat(DateUtility.formatTime(employeeRoaster.getHrShift().getToTime()));
    reportDto.setEmployeeId(employeeRoaster.getEmployeeId());
    reportDto.setEmployeeName(employeeRoaster.getEmployee().getFullName());
    reportDto.setDesignation(employeeRoaster.getEmployee().getDesignation());
    reportDto.setMobileNumber(employeeRoaster.getEmployee().getContactNumber());
    reportDto.setWardId(employeeRoaster.getWardId());
    reportDto.setWardName(employeeRoaster.getWardName());
    reportDto.setWorkingAreaId(employeeRoaster.getWorkingAreaId());
    reportDto.setWorkingAreaName(employeeRoaster.getWorkingAreaName());
    return reportDto;
  }

}
