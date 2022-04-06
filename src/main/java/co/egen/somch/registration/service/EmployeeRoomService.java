package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.controller.request_dto.EmployeeRoomSearchDto;
import co.egen.somch.registration.dto.EmployeeRoomDto;
import co.egen.somch.registration.dto.projection.EmployeeRoomProjection;
import co.egen.somch.registration.dto.projection.QDepartmentRoomProjection;
import co.egen.somch.registration.dto.projection.QEmployeeRoomProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.enums.EmployeeTypeEnum;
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
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeRoomService {

  private final EntityManager entityManager;
  private final EmployeeRoomRepository employeeRoomRepository;
  private final EntityValidationService entityValidationService;

  public EmployeeRoomDto save(EmployeeRoomDto employeeRoomDto) {
    entityValidationService.validateEmployee(employeeRoomDto.getEmployee().getId());
    entityValidationService.validateRoom(employeeRoomDto.getRoom().getId());

    EmployeeRoom employeeRoom = EmployeeRoomTransformService.mapEmployeeRoom(new EmployeeRoom(),employeeRoomDto);
    EmployeeRoom savedEmployeeRoom =employeeRoomRepository.save(employeeRoom);
    return EmployeeRoomTransformService.mapEmployeeRoomDto(savedEmployeeRoom, new EmployeeRoomDto());
  }

  public EmployeeRoomDto update(String id, EmployeeRoomDto employeeRoomDto) {
    Optional<EmployeeRoom> employeeRoomOptional = employeeRoomRepository.findById(id);
    if (employeeRoomOptional.isEmpty()) {
      throw new NotFoundException(String.format("EmployeeRoom not found with id [%s]", id));
    }
    var ref = new Object() {
      EmployeeRoom updatedEmployeeRoom;
    };
    Employee employee = entityValidationService.validateEmployee(employeeRoomDto.getEmployeeId());
    Room room = entityValidationService.validateRoom(employeeRoomDto.getRoomId());
    employeeRoomOptional.ifPresent(employeeRoom -> {
      employeeRoom.setEmployee(employee);
      employeeRoom.setRoom(room);
      ref.updatedEmployeeRoom = employeeRoomRepository.save(employeeRoom);
    });
    return EmployeeRoomTransformService.mapEmployeeRoomDto(ref.updatedEmployeeRoom, new EmployeeRoomDto());
  }

  public void disableEmployeeRoom(String id) {
    Optional<EmployeeRoom> employeeRoomOptional = employeeRoomRepository.findById(id);
    if (employeeRoomOptional.isEmpty()) {
      throw new NotFoundException(String.format("EmployeeRoom not found with id [%s]", id));
    }
    employeeRoomOptional.ifPresent(employeeRoom -> {
      employeeRoom.setEnabled(false);
      employeeRoomRepository.save(employeeRoom);
    });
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
      whereCondition.or(er.employee.fullName.eq(employeeRoomSearchDto.getSearchTerm()));
      whereCondition.or(er.employee.firstName.eq(employeeRoomSearchDto.getSearchTerm()));
      whereCondition.or(er.employee.lastName.eq(employeeRoomSearchDto.getSearchTerm()));
      whereCondition.or(er.roomId.containsIgnoreCase(employeeRoomSearchDto.getSearchTerm()));
      whereCondition.or(er.room.name.containsIgnoreCase(employeeRoomSearchDto.getSearchTerm()));
      whereCondition.or(er.room.floorName.containsIgnoreCase(employeeRoomSearchDto.getSearchTerm()));

    }
    Pageable pageable = PageRequest.of(employeeRoomSearchDto.getPage(), employeeRoomSearchDto.getSize());
    query.from(er)
        .leftJoin(er.employee, e)
        .leftJoin(er.room, r)
        .where(whereCondition.and(er.enabled.eq(true)))
        .orderBy(er.createdBy.desc())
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
    entityValidationService.validateDepartment(departmentId);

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
      .select(new QEmployeeRoomProjection(er.id, e.id, e.emailPersonal, e.contactNumber,
        e.fullName, e.firstName, e.lastName, e.fatherName, e.motherName, e.employeeTypeEnumKey,r.id,
        r.name, r.description, r.capacity, r.size, r.floorName))
      .fetch();
  }
}
