package co.egen.somch.registration.service;


import co.egen.somch.registration.controller.request_dto.RoomEmployeeSearchDto;
import co.egen.somch.registration.dto.projection.RoomEmployeeProjection;
import co.egen.somch.registration.dto.projection.QRoomEmployeeProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.RoomEmployeePredicateService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class RoomEmployeeProjectionService {
  
  private final EntityManager entityManager;
  private final EntityValidationService entityValidationService;
  
  public Page<RoomEmployeeProjection> getDepartmentEmployeeRoomSearchPage(
      RoomEmployeeSearchDto derSearchDto ) {
    
    final QEmployeeDepartment employeeDepartment = QEmployeeDepartment.employeeDepartment;
    final QEmployeeRoom employeeRoom = QEmployeeRoom.employeeRoom;
    final QRoom room = QRoom.room;
    final QEmployee employee = QEmployee.employee;
    
    Predicate predicateWhereCondition = RoomEmployeePredicateService.departmentEmployeeRoomPredicateSearch(derSearchDto);
    Pageable pageable = PageRequest.of(derSearchDto.getPage(), derSearchDto.getSize());
    
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
    query.from(room)
        .leftJoin(room.employeeRoomList,employeeRoom)
        .leftJoin(employeeRoom.employee,employee)
        .where(predicateWhereCondition)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset());
    
    List<RoomEmployeeProjection> roomEmployeeProjectionList = query
        .select(
            new QRoomEmployeeProjection(
                room.id, room.name,
                employee.id, employee.fullName
            )
        )
        .fetch();
    
    return new PageImpl<>(roomEmployeeProjectionList, pageable, query.fetchCount());
  }
  
  /*public Page<RoomEmployeeProjection> getDepartmentEmployeeRoomSearchList(
      RoomEmployeeSearchDto derSearchDto
  ) {
    
    final QDepartmentRoom departmentRoom = QDepartmentRoom.departmentRoom;
    final QEmployeeDepartment employeeDepartment = QEmployeeDepartment.employeeDepartment;
    final QEmployeeRoom employeeRoom = QEmployeeRoom.employeeRoom;
    final QRoom room = QRoom.room;
    final QDepartment department = QDepartment.department;
    final QEmployee employee = QEmployee.employee;
    
    Predicate predicateWhereCondition = RoomEmployeePredicateService.departmentEmployeeRoomPredicateSearch(derSearchDto);
    
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
    List<RoomEmployeeProjection> departmentRoomEmployeeProjectionList = query.from(departmentRoom)
        .innerJoin(departmentRoom.room, room)
        .innerJoin(departmentRoom.department, department)
        .leftJoin(employeeRoom).on(employeeRoom.roomId.eq(departmentRoom.roomId))
        .leftJoin(employeeDepartment).on(employeeDepartment.departmentId.eq(departmentRoom.departmentId))
        .innerJoin(employeeRoom.employee, employee)
        .where(predicateWhereCondition)
        .select(
            new QDepartmentEmployeeRoomProjection(
                departmentRoom.id, employeeDepartment.id, employeeRoom.id,
                department.id, department.name,
                employee.id, employee.employeeId, employee.email,employee.emailPersonal,employee.emailOfficial,
                employee.contactNumber, employee.fullName, employee.firstName, employee.lastName, employee.fatherName,
                employee.motherName,employee.employeeTypeEnumKey,employee.employeeTypeEnumValue,
                room.id, room.name, room.description, room.capacity, room.size, room.floorName
            )
        )
        .fetch();
    
    return new PageImpl<>(departmentRoomEmployeeProjectionList);
  }*/
}
