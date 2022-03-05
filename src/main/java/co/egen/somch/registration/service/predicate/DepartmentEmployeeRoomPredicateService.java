package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.DepartmentEmployeeRoomSearchDto;
import co.egen.somch.registration.controller.request_dto.DepartmentSearchDto;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.enums.EmployeeTypeEnum;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class DepartmentEmployeeRoomPredicateService {

  private final static QDepartmentRoom departmentRoom = QDepartmentRoom.departmentRoom;
  private final static QEmployeeDepartment employeeDepartment = QEmployeeDepartment.employeeDepartment;
  private final static QEmployeeRoom employeeRoom = QEmployeeRoom.employeeRoom;
  private final static QRoom room = QRoom.room;
  private final static QDepartment department = QDepartment.department;
  private final static QEmployee employee = QEmployee.employee;
	
	public static Predicate departmentEmployeeRoomPredicateSearch(DepartmentEmployeeRoomSearchDto derSearchDto) {
		BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(derSearchDto.getDepartmentId())) {
      builder.and(department.id.eq(derSearchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(derSearchDto.getEmployeeId())) {
      builder.and(employee.id.eq(derSearchDto.getEmployeeId()));
    }
    if (!StringUtils.isEmpty(derSearchDto.getEmployeeType())) {
      builder.and(employee.employeeTypeEnumKey.eq(EmployeeTypeEnum.valueOf(derSearchDto.getEmployeeType())));
    }
    if (!StringUtils.isEmpty(derSearchDto.getRoomId())) {
      builder.and(room.id.eq(derSearchDto.getRoomId()));
    }
    builder.and(
      departmentRoom.enabled.eq(true)
        .and(employeeRoom.enabled.eq(true))
        .and(employeeDepartment.enabled.eq(true))
    );

		return builder;
	}

}
