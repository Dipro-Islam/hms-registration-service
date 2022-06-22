package co.egen.somch.registration.service.predicate;

import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import co.egen.somch.registration.controller.request_dto.RoomEmployeeSearchDto;
import co.egen.somch.registration.entity.QEmployee;
import co.egen.somch.registration.entity.QRoom;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class RoomEmployeePredicateService {

  private final static QRoom room = QRoom.room;
  private final static QEmployee employee = QEmployee.employee;
  
  public static Predicate departmentEmployeeRoomPredicateSearch(RoomEmployeeSearchDto derSearchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    
    if (!StringUtils.isEmpty(derSearchDto.getEmployeeId())) {
      builder.and(employee.id.eq(derSearchDto.getEmployeeId()));
    }
    if (!StringUtils.isEmpty(derSearchDto.getEmployeeType())) {
      builder.and(employee.employeeTypeEnumKey.eq(EmployeeTypeEnum.valueOf(derSearchDto.getEmployeeType())));
    }
    if (!StringUtils.isEmpty(derSearchDto.getRoomId())) {
      builder.and(room.id.eq(derSearchDto.getRoomId()));
    }
    
    /*builder.and(
        departmentRoom.enabled.eq(true)
            .and(employeeRoom.enabled.eq(true))
            .and(employeeDepartment.enabled.eq(true))
    );*/
    
    return builder;
  }
  
}
