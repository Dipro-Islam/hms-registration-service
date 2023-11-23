package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.DepartmentRoomSearchDto;
import co.egen.somch.registration.entity.QDepartment;
import co.egen.somch.registration.entity.QDepartmentRoom;
import co.egen.somch.registration.entity.QRoom;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.Objects;

public class DepartmentRoomPredicateService {

  private static final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
  private static final QRoom qRoom = QRoom.room;
  private static final QDepartment qDepartment = QDepartment.department;

  public static Predicate getDepartmentRoomSearchPredicate(DepartmentRoomSearchDto departmentRoomSearchDto) {
    BooleanBuilder bb = new BooleanBuilder();
    if (Objects.nonNull(departmentRoomSearchDto.getId())) {
      bb.and(qDepartmentRoom.id.eq(departmentRoomSearchDto.getId()));
    }
    if (!CollectionUtils.isEmpty(departmentRoomSearchDto.getDepartmentIdList())) {
      bb.and(qDepartmentRoom.departmentId.in(departmentRoomSearchDto.getDepartmentIdList()));
    }
    if (!CollectionUtils.isEmpty(departmentRoomSearchDto.getRoomIdList())) {
      bb.or(qDepartmentRoom.roomId.in(departmentRoomSearchDto.getRoomIdList()));
    }
    if (!StringUtils.isEmpty(departmentRoomSearchDto.getSearchTerm())) {
      bb.or(qDepartmentRoom.departmentId.containsIgnoreCase(departmentRoomSearchDto.getSearchTerm()));
      bb.or(qDepartmentRoom.department.name.eq(departmentRoomSearchDto.getSearchTerm()));
      bb.or(qDepartmentRoom.roomId.containsIgnoreCase(departmentRoomSearchDto.getSearchTerm()));
      bb.or(qDepartmentRoom.room.name.containsIgnoreCase(departmentRoomSearchDto.getSearchTerm()));
      bb.or(qDepartmentRoom.room.floorName.containsIgnoreCase(departmentRoomSearchDto.getSearchTerm()));
    }
    if (!Objects.isNull(departmentRoomSearchDto.getEnabled())) {
      bb.and(qDepartmentRoom.enabled.eq(departmentRoomSearchDto.getEnabled()));
    }
    if (!Objects.isNull(departmentRoomSearchDto.getRoomEnabled())) {
      bb.and(qDepartmentRoom.room.enabled.eq(departmentRoomSearchDto.getRoomEnabled()));
    }
    if (!Objects.isNull(departmentRoomSearchDto.getDepartmentEnabled())) {
      bb.and(qDepartmentRoom.department.enabled.eq(departmentRoomSearchDto.getDepartmentEnabled()));
    }
    if (!CollectionUtils.isEmpty(departmentRoomSearchDto.getDepartmentTypeList())) {
      if (departmentRoomSearchDto.getDepartmentTypeList().contains("opd")) {
        bb.and(qDepartmentRoom.department.opd.eq(true));
      }
      if (departmentRoomSearchDto.getDepartmentTypeList().contains("ipd")) {
        bb.and(qDepartmentRoom.department.ipd.eq(true));
      }
      if (departmentRoomSearchDto.getDepartmentTypeList().contains("dental")) {
        bb.and(qDepartmentRoom.department.dental.eq(true));
      }
      if (departmentRoomSearchDto.getDepartmentTypeList().contains("eye")) {
        bb.and(qDepartmentRoom.department.eye.eq(true));
      }
      if (departmentRoomSearchDto.getDepartmentTypeList().contains("emergency")) {
        bb.and(qDepartmentRoom.department.emergency.eq(true));
      }
      if (departmentRoomSearchDto.getDepartmentTypeList().contains("radiology")) {
        bb.and(qDepartmentRoom.department.radiology.eq(true));
      }
      if (departmentRoomSearchDto.getDepartmentTypeList().contains("pathology")) {
        bb.and(qDepartmentRoom.department.pathology.eq(true));
      }
      if (departmentRoomSearchDto.getDepartmentTypeList().contains("laboratory")) {
        bb.and(qDepartmentRoom.department.laboratory.eq(true));
      }
      if (departmentRoomSearchDto.getDepartmentTypeList().contains("telemedicine")) {
        bb.and(qDepartmentRoom.department.telemedicine.eq(true));
      }
    }
    return bb;
  }


}
