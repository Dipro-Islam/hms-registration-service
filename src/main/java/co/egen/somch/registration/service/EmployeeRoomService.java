package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeRoomDto;
import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import co.egen.somch.registration.controller.request_dto.EmployeeRoomSearchDto;
import co.egen.somch.registration.dto.projection.EmployeeRoomProjection;
import co.egen.somch.registration.dto.projection.QEmployeeRoomProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.EmployeeRoomRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.transform.EmployeeRoomTransformService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeRoomService {

  private final EntityManager entityManager;
  private final EmployeeRoomRepository employeeRoomRepository;
  private final EntityValidationService entityValidationService;

  public EmployeeRoomDto save(EmployeeRoomDto employeeRoomDto) {

    var employeeId = employeeRoomDto.getEmployeeId();
    var roomId = employeeRoomDto.getRoomId();

    var employee = entityValidationService.validateEmployee(employeeId);
    var room = entityValidationService.validateRoom(roomId);

    if(employeeRoomRepository.findByEmployeeIdAndRoomId(employeeId, roomId).isPresent()) {
      throw new IllegalArgumentException(String
              .format("Employee [%s] already assigned in the room [%s]", employee.getFullName(), room.getName()));
    }

    EmployeeRoom employeeRoom = EmployeeRoomTransformService.mapEmployeeRoom(new EmployeeRoom(),employeeRoomDto);
    employeeRoom.setEmployee(employee);
    employeeRoom.setRoom(room);
    EmployeeRoom savedEmployeeRoom =employeeRoomRepository.save(employeeRoom);
    return EmployeeRoomTransformService.mapEmployeeRoomDto(savedEmployeeRoom, new EmployeeRoomDto());
  }

  public EmployeeRoomDto update(String id, EmployeeRoomDto employeeRoomDto) {

    var employeeRoom = entityValidationService.validateEmployeeRoom(id);

    var employeeId = employeeRoomDto.getEmployeeId();
    var roomId = employeeRoomDto.getRoomId();

    var employee = entityValidationService.validateEmployee(employeeId);
    var room = entityValidationService.validateRoom(roomId);

    if ((!Objects.equals(employeeRoom.getEmployeeId(), employee)
            && !Objects.equals(employeeRoom.getRoomId(), roomId))
            && employeeRoomRepository.findByEmployeeIdAndRoomId(employeeId, roomId).isPresent()) {
      throw new IllegalArgumentException(String
              .format("Employee [%s] already assigned in the room [%s]", employee.getFullName(), room.getName()));
    }

    employeeRoom.setEmployee(employee);
    employeeRoom.setRoom(room);
    employeeRoom = employeeRoomRepository.save(employeeRoom);

    return EmployeeRoomTransformService.mapEmployeeRoomDto(employeeRoom, new EmployeeRoomDto());
  }

  public void disableEmployeeRoom(String id) {

    var employeeRoom = entityValidationService.validateEmployeeRoom(id);
    employeeRoom.setEnabled(false);
    employeeRoomRepository.save(employeeRoom);
  }

  public EmployeeRoomProjection getEmployeeRoomById(String id) {
    entityValidationService.validateEmployeeRoom(id);
    final QEmployeeRoom er = QEmployeeRoom.employeeRoom;
    final QRoom r = QRoom.room;
    final QEmployee e = QEmployee.employee;
    final JPAQuery<EmployeeRoom> query = new JPAQuery<>(entityManager);

    return query.from(er)
        .leftJoin(er.employee, e)
        .leftJoin(er.room, r)
        .where(er.enabled.eq(true).and(er.id.eq(id)))
        .select(new QEmployeeRoomProjection(er.id, e.id, e.emailPersonal, e.contactNumber,
            e.fullName, e.firstName, e.lastName, e.fatherName, e.motherName,e.employeeTypeEnumKey, r.id,
            r.name, r.description, r.capacity, r.size, r.floorName))
        .fetchFirst();
  }

  public Page<EmployeeRoomProjection> getAllEmployeeRoomPage(EmployeeRoomSearchDto employeeRoomSearchDto) {

    final QEmployeeRoom er = QEmployeeRoom.employeeRoom;
    final QRoom r = QRoom.room;
    final QEmployee e = QEmployee.employee;

    BooleanBuilder whereCondition = new BooleanBuilder();
    final JPAQuery<EmployeeRoom> query = new JPAQuery<>(entityManager);
    if (!StringUtils.isEmpty(employeeRoomSearchDto.getSearchTerm())) {
      whereCondition.or(er.employeeId.containsIgnoreCase(employeeRoomSearchDto.getSearchTerm()));
      whereCondition.or(er.employee.fullName.containsIgnoreCase(employeeRoomSearchDto.getSearchTerm()));
      whereCondition.or(er.employee.firstName.containsIgnoreCase(employeeRoomSearchDto.getSearchTerm()));
      whereCondition.or(er.employee.lastName.containsIgnoreCase(employeeRoomSearchDto.getSearchTerm()));
      whereCondition.or(er.roomId.containsIgnoreCase(employeeRoomSearchDto.getSearchTerm()));
      whereCondition.or(er.room.name.containsIgnoreCase(employeeRoomSearchDto.getSearchTerm()));
      whereCondition.or(er.room.floorName.containsIgnoreCase(employeeRoomSearchDto.getSearchTerm()));
    }
    Pageable pageable = PageRequest.of(employeeRoomSearchDto.getPage(), employeeRoomSearchDto.getSize());
    query.from(er)
        .leftJoin(er.employee, e)
        .leftJoin(er.room, r)
        .where(whereCondition.and(er.enabled.eq(true)))
        .orderBy(er.employee.fullName.asc())
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset());

    List<EmployeeRoomProjection> employeeRoomProjectionList = query
        .select(new QEmployeeRoomProjection(er.id, e.id, e.emailPersonal, e.contactNumber,
            e.fullName, e.firstName, e.lastName, e.fatherName, e.motherName,e.employeeTypeEnumKey, r.id,
            r.name, r.description, r.capacity, r.size, r.floorName))
        .fetch();
    return new PageImpl<>(employeeRoomProjectionList, pageable, query.fetchCount());
  }

  public Page<EmployeeRoomProjection> getAllEmployeeRoomList() {
    final QEmployeeRoom er = QEmployeeRoom.employeeRoom;
    final QRoom r = QRoom.room;
    final QEmployee e = QEmployee.employee;
    final JPAQuery<EmployeeRoom> query = new JPAQuery<>(entityManager);

    List<EmployeeRoomProjection> employeeRoomProjectionList = query.from(er)
        .leftJoin(er.employee, e)
        .leftJoin(er.room, r)
        .where(er.enabled.eq(true))
        .orderBy(er.createdBy.desc())
        .select(new QEmployeeRoomProjection(er.id, e.id, e.emailPersonal, e.contactNumber,
            e.fullName, e.firstName, e.lastName, e.fatherName, e.motherName, e.employeeTypeEnumKey,r.id,
            r.name, r.description, r.capacity, r.size, r.floorName))
        .fetch();
    return new PageImpl<>(employeeRoomProjectionList);
  }

  public List<EmployeeRoomProjection> getAllEmployeeRoomByDepartmentIdOrEmployeeType(String departmentId, String employeeType) {

    final QDepartmentRoom dr = QDepartmentRoom.departmentRoom;
    final QEmployeeRoom er = QEmployeeRoom.employeeRoom;
    final QRoom r = QRoom.room;
    final QDepartment d = QDepartment.department;
    final QEmployee e = QEmployee.employee;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);

    BooleanBuilder whereCondition = new BooleanBuilder();
    if (Objects.nonNull(employeeType)) {
      whereCondition.and(e.employeeTypeEnumKey.eq(EmployeeTypeEnum.valueOf(employeeType)));
    }

    return query.from(er)
      .leftJoin(er.employee, e)
      .leftJoin(er.room, r)
      .leftJoin(dr).on(dr.roomId.eq(er.roomId))
      .where(
        er.enabled.eq(true)
          .and(dr.enabled.eq(true))
          .and(dr.departmentId.eq(departmentId))
          .and(whereCondition)
      )
      .orderBy(r.name.asc())
      .select(new QEmployeeRoomProjection(er.id, e.id, e.emailPersonal, e.contactNumber,
        e.fullName, e.firstName, e.lastName, e.fatherName, e.motherName, e.employeeTypeEnumKey,r.id,
        r.name, r.description, r.capacity, r.size, r.floorName))
      .fetch();
  }
}
