package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.DepartmentRoomDto;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.controller.request_dto.DepartmentRoomSearchDto;
import co.egen.somch.registration.dto.projection.DepartmentRoomProjection;
import co.egen.somch.registration.dto.projection.QDepartmentRoomProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.DepartmentRoomRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.transform.DepartmentRoomTransformService;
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
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class DepartmentRoomService {

  private final EntityManager entityManager;
  private final EmployeeResourceWiseAccessService employeeResourceWiseAccessService;
  private final EmployeeResourceWiseAccessServiceForRoom employeeResourceWiseAccessServiceForRoom;
  private final DepartmentRoomRepository departmentRoomRepository;
  private final EntityValidationService entityValidationService;

  public DepartmentRoomDto save(DepartmentRoomDto departmentRoomDto) {
    entityValidationService.validateDepartment(departmentRoomDto.getDepartment().getId());
    entityValidationService.validateRoom(departmentRoomDto.getRoom().getId());

    DepartmentRoom departmentRoom = DepartmentRoomTransformService.mapDepartmentRoom(new DepartmentRoom(), departmentRoomDto);
    DepartmentRoom savedDepartmentRoom = departmentRoomRepository.save(departmentRoom);
    return DepartmentRoomTransformService.mapDepartmentRoomDto(savedDepartmentRoom, new DepartmentRoomDto());
  }

  public DepartmentRoomDto update(String id, DepartmentRoomDto departmentRoomDto) {
    Optional<DepartmentRoom> departmentRoomOptional = departmentRoomRepository.findById(id);
    if (departmentRoomOptional.isEmpty()) {
      throw new NotFoundException(String.format("DepartmentRoom not found with id [%s]", id));
    }
    var ref = new Object() {
      DepartmentRoom updatedDepartmentRoom;
    };
    Department department = entityValidationService.validateDepartment(departmentRoomDto.getDepartment().getId());
    Room room = entityValidationService.validateRoom(departmentRoomDto.getRoom().getId());
    departmentRoomOptional.ifPresent(departmentRoom -> {
      departmentRoom.setDepartment(department);
      departmentRoom.setRoom(room);
      ref.updatedDepartmentRoom = departmentRoomRepository.save(departmentRoom);
    });
    return DepartmentRoomTransformService.mapDepartmentRoomDto(ref.updatedDepartmentRoom, new DepartmentRoomDto());
  }

  public void disableDepartmentRoom(String id) {
    Optional<DepartmentRoom> departmentRoomOptional = departmentRoomRepository.findById(id);
    if (departmentRoomOptional.isEmpty()) {
      throw new NotFoundException(String.format("DepartmentRoom not found with id [%s]", id));
    }
    departmentRoomOptional.ifPresent(departmentRoom -> {
      departmentRoom.setEnabled(false);
      departmentRoomRepository.save(departmentRoom);
    });
  }

  public void enableDepartmentRoom(String id) {
    Optional<DepartmentRoom> departmentRoomOptional = departmentRoomRepository.findById(id);
    if (departmentRoomOptional.isEmpty()) {
      throw new NotFoundException(String.format("DepartmentRoom not found with id [%s]", id));
    }
    departmentRoomOptional.ifPresent(departmentRoom -> {
      departmentRoom.setEnabled(true);
      departmentRoomRepository.save(departmentRoom);
    });
  }

  public void disableAllByRoomId(String roomId) {
    entityValidationService.validateRoom(roomId);
    var departmentRoomList = departmentRoomRepository.findAllByRoomId(roomId);
    for (DepartmentRoom departmentRoom : departmentRoomList) {
      departmentRoom.setEnabled(false);
      departmentRoomRepository.save(departmentRoom);
    }
  }

  public List<DepartmentRoom> findAllDisabledAndNondisabledByRoomId(String roomId) {
    return departmentRoomRepository.findAllByRoomId(roomId);
  }

  public DepartmentRoomProjection getDepartmentRoomById(String id) {
    entityValidationService.validateDepartmentRoom(id);
    final QDepartmentRoom dr = QDepartmentRoom.departmentRoom;
    final QRoom r = QRoom.room;
    final QDepartment d = QDepartment.department;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);

    return query.from(dr)
      .leftJoin(dr.department, d)
      .leftJoin(dr.room, r)
      .where(dr.enabled.eq(true).and(dr.id.eq(id)))
      .select(new QDepartmentRoomProjection(dr.id, d.id, d.name, r.id,
        r.name, r.description, r.capacity, r.size, r.floorName))
      .fetchFirst();
  }

  public Page<DepartmentRoomProjection> getAllDepartmentRoomPage(DepartmentRoomSearchDto departmentRoomSearchDto) {
    final QDepartmentRoom dr = QDepartmentRoom.departmentRoom;
    final QRoom r = QRoom.room;
    final QDepartment d = QDepartment.department;

    BooleanBuilder whereCondition = new BooleanBuilder();
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);

    if (!CollectionUtils.isEmpty(departmentRoomSearchDto.getDepartmentIdList())) {
      whereCondition.and(dr.departmentId.in(departmentRoomSearchDto.getDepartmentIdList()));
    }
    if (!CollectionUtils.isEmpty(departmentRoomSearchDto.getRoomIdList())) {
      whereCondition.or(dr.roomId.in(departmentRoomSearchDto.getRoomIdList()));
    }

    if (!StringUtils.isEmpty(departmentRoomSearchDto.getSearchTerm())) {
      whereCondition.or(dr.departmentId.containsIgnoreCase(departmentRoomSearchDto.getSearchTerm()));
      whereCondition.or(dr.department.name.eq(departmentRoomSearchDto.getSearchTerm()));
      whereCondition.or(dr.roomId.containsIgnoreCase(departmentRoomSearchDto.getSearchTerm()));
      whereCondition.or(dr.room.name.containsIgnoreCase(departmentRoomSearchDto.getSearchTerm()));
      whereCondition.or(dr.room.floorName.containsIgnoreCase(departmentRoomSearchDto.getSearchTerm()));
    }


    if (!CollectionUtils.isEmpty(departmentRoomSearchDto.getDepartmentTypeList())) {
      if(departmentRoomSearchDto.getDepartmentTypeList().contains("opd")){
        whereCondition.and(dr.department.opd.eq(true));
      }
      if(departmentRoomSearchDto.getDepartmentTypeList().contains("ipd")){
        whereCondition.and(dr.department.ipd.eq(true));
      }
      if(departmentRoomSearchDto.getDepartmentTypeList().contains("dental")){
        whereCondition.and(dr.department.dental.eq(true));
      }
      if(departmentRoomSearchDto.getDepartmentTypeList().contains("eye")){
        whereCondition.and(dr.department.eye.eq(true));
      }
      if(departmentRoomSearchDto.getDepartmentTypeList().contains("emergency")){
        whereCondition.and(dr.department.emergency.eq(true));
      }
      if(departmentRoomSearchDto.getDepartmentTypeList().contains("radiology")){
        whereCondition.and(dr.department.radiology.eq(true));
      }
      if(departmentRoomSearchDto.getDepartmentTypeList().contains("pathology")){
        whereCondition.and(dr.department.pathology.eq(true));
      }
      if(departmentRoomSearchDto.getDepartmentTypeList().contains("laboratory")){
        whereCondition.and(dr.department.laboratory.eq(true));
      }
    }


    Pageable pageable = PageRequest.of(departmentRoomSearchDto.getPage(), departmentRoomSearchDto.getSize());
    query.from(dr)
      .leftJoin(dr.department, d)
      .leftJoin(dr.room, r)
      .where(whereCondition.and(dr.enabled.eq(true)))
      .orderBy(dr.createdBy.desc())
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset());

    List<DepartmentRoomProjection> departmentRoomProjectionList = query
      .select(new QDepartmentRoomProjection(dr.id, d.id, d.name, r.id,
        r.name, r.description, r.capacity, r.size, r.floorName))
      .fetch();
    return new PageImpl<>(departmentRoomProjectionList, pageable, query.fetchCount());
  }

  public Page<DepartmentRoomProjection> getAllDepartmentRoomList() {
    final QDepartmentRoom dr = QDepartmentRoom.departmentRoom;
    final QRoom r = QRoom.room;
    final QDepartment d = QDepartment.department;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);

    List<DepartmentRoomProjection> departmentRoomProjectionList = query.from(dr)
      .leftJoin(dr.department, d)
      .leftJoin(dr.room, r)
      .where(dr.enabled.eq(true))
      .orderBy(dr.createdBy.desc())
      .select(new QDepartmentRoomProjection(dr.id, d.id, d.name, r.id,
        r.name, r.description, r.capacity, r.size, r.floorName))
      .fetch();
    return new PageImpl<>(departmentRoomProjectionList);
  }

  public List<DepartmentRoomProjection> getByCurrentEmployeeId() {

    var roomIdList = employeeResourceWiseAccessServiceForRoom.roomListByCurrentEmployee(Arrays.asList(ResourceWiseAccessEnum.CAN_PRESCRIBE_IN_ROOM))
      .stream().map(er -> er.getRoomId())
      .distinct().collect(Collectors.toList());

    final QDepartmentRoom dr = QDepartmentRoom.departmentRoom;
    final QRoom r = QRoom.room;
    final QDepartment d = QDepartment.department;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);

    return query.from(dr)
      .innerJoin(dr.room, r)
      .innerJoin(dr.department, d)
      .where(
        dr.enabled.eq(true)
          .and(dr.roomId.in(roomIdList))
      )
      .select(new QDepartmentRoomProjection(dr.id, d.id, d.name, r.id,
        r.name, r.description, r.capacity, r.size, r.floorName))
      .fetch();
  }


  public List<DepartmentRoomProjection> getAllByDepartmentId(String departmentId) {

    final QDepartmentRoom dr = QDepartmentRoom.departmentRoom;
    final QRoom r = QRoom.room;
    final QDepartment d = QDepartment.department;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);

    return query.from(dr)
      .innerJoin(dr.room, r)
      .innerJoin(dr.department, d)
      .where(
        dr.enabled.eq(true)
          .and(dr.departmentId.eq(departmentId))
      )
      .select(new QDepartmentRoomProjection(dr.id, d.id, d.name, r.id,
        r.name, r.description, r.capacity, r.size, r.floorName))
      .fetch();
  }

}
