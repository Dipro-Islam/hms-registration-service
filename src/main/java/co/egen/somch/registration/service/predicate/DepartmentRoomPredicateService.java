package co.egen.somch.registration.service.predicate;

import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import co.egen.somch.registration.controller.request_dto.DepartmentRoomSearchDto;
import co.egen.somch.registration.controller.request_dto.EmployeeSearchDto;
import co.egen.somch.registration.entity.QDepartment;
import co.egen.somch.registration.entity.QDepartmentRoom;
import co.egen.somch.registration.entity.QEmployee;
import co.egen.somch.registration.entity.QRoom;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.Arrays;
import java.util.Objects;

public class DepartmentRoomPredicateService {


  private static final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
  private static final QRoom qRoom = QRoom.room;
  private static final QDepartment qDepartment = QDepartment.department;

  public static Predicate getDepartmentRoomSearchPredicate(DepartmentRoomSearchDto departmentRoomSearchDto) {


    BooleanBuilder whereCondition = new BooleanBuilder();

    if (!CollectionUtils.isEmpty(departmentRoomSearchDto.getDepartmentIdList())) {
      whereCondition.and(qDepartmentRoom.departmentId.in(departmentRoomSearchDto.getDepartmentIdList()));
    }
    if (!CollectionUtils.isEmpty(departmentRoomSearchDto.getRoomIdList())) {
      whereCondition.or(qDepartmentRoom.roomId.in(departmentRoomSearchDto.getRoomIdList()));
    }

    if (!StringUtils.isEmpty(departmentRoomSearchDto.getSearchTerm())) {
      whereCondition.or(qDepartmentRoom.departmentId.containsIgnoreCase(departmentRoomSearchDto.getSearchTerm()));
      whereCondition.or(qDepartmentRoom.department.name.eq(departmentRoomSearchDto.getSearchTerm()));
      whereCondition.or(qDepartmentRoom.roomId.containsIgnoreCase(departmentRoomSearchDto.getSearchTerm()));
      whereCondition.or(qDepartmentRoom.room.name.containsIgnoreCase(departmentRoomSearchDto.getSearchTerm()));
      whereCondition.or(qDepartmentRoom.room.floorName.containsIgnoreCase(departmentRoomSearchDto.getSearchTerm()));
    }

    if (!Objects.isNull(departmentRoomSearchDto.getEnabled())) {
      whereCondition.and(qDepartmentRoom.enabled.eq(departmentRoomSearchDto.getEnabled()));
    }

    if (!Objects.isNull(departmentRoomSearchDto.getRoomEnabled())) {
      whereCondition.and(qDepartmentRoom.room.enabled.eq(departmentRoomSearchDto.getRoomEnabled()));
    }

    if (!Objects.isNull(departmentRoomSearchDto.getDepartmentEnabled())) {
      whereCondition.and(qDepartmentRoom.department.enabled.eq(departmentRoomSearchDto.getDepartmentEnabled()));
    }

    if (!CollectionUtils.isEmpty(departmentRoomSearchDto.getDepartmentTypeList())) {
      if(departmentRoomSearchDto.getDepartmentTypeList().contains("opd")){
        whereCondition.and(qDepartmentRoom.department.opd.eq(true));
      }
      if(departmentRoomSearchDto.getDepartmentTypeList().contains("ipd")){
        whereCondition.and(qDepartmentRoom.department.ipd.eq(true));
      }
      if(departmentRoomSearchDto.getDepartmentTypeList().contains("dental")){
        whereCondition.and(qDepartmentRoom.department.dental.eq(true));
      }
      if(departmentRoomSearchDto.getDepartmentTypeList().contains("eye")){
        whereCondition.and(qDepartmentRoom.department.eye.eq(true));
      }
      if(departmentRoomSearchDto.getDepartmentTypeList().contains("emergency")){
        whereCondition.and(qDepartmentRoom.department.emergency.eq(true));
      }
      if(departmentRoomSearchDto.getDepartmentTypeList().contains("radiology")){
        whereCondition.and(qDepartmentRoom.department.radiology.eq(true));
      }
      if(departmentRoomSearchDto.getDepartmentTypeList().contains("pathology")){
        whereCondition.and(qDepartmentRoom.department.pathology.eq(true));
      }
      if(departmentRoomSearchDto.getDepartmentTypeList().contains("laboratory")){
        whereCondition.and(qDepartmentRoom.department.laboratory.eq(true));
      }
    }
   ;
    return whereCondition;

  }

}
