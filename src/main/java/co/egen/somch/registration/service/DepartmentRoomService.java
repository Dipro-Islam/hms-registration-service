package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.dto.registration_service.DepartmentRoomDto;
import co.egen.somch.common.dto.registration_service.RoomDto;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.utill.TransformUtil;
import co.egen.somch.registration.controller.request_dto.DepartmentRoomSearchDto;
import co.egen.somch.registration.dto.projection.DepartmentRoomProjection;
import co.egen.somch.registration.dto.projection.QDepartmentRoomProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.DepartmentRoomRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.DepartmentRoomPredicateService;
import co.egen.somch.registration.service.transform.DepartmentRoomTransformService;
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
import java.util.Arrays;
import java.util.List;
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

  @org.springframework.transaction.annotation.Transactional
  public DepartmentRoomDto save(DepartmentRoomDto departmentRoomDto) {
    entityValidationService.validateDepartment(departmentRoomDto.getDepartmentDto().getId());
    entityValidationService.validateRoom(departmentRoomDto.getRoomDto().getId());
    DepartmentRoom departmentRoom = DepartmentRoomTransformService.mapDepartmentRoom(new DepartmentRoom(), departmentRoomDto);
    DepartmentRoom savedDepartmentRoom = departmentRoomRepository.save(departmentRoom);
    return DepartmentRoomTransformService.mapDepartmentRoomDto(savedDepartmentRoom, new DepartmentRoomDto());
  }

  @org.springframework.transaction.annotation.Transactional
  public DepartmentRoomDto update(String id, DepartmentRoomDto departmentRoomDto) {
    Optional<DepartmentRoom> departmentRoomOptional = departmentRoomRepository.findById(id);
    if (departmentRoomOptional.isEmpty()) {
      throw new UserInformException(String.format("DepartmentRoom not found with id [%s]", id));
    }
    var ref = new Object() {
      DepartmentRoom updatedDepartmentRoom;
    };
    Department department = entityValidationService.validateDepartment(departmentRoomDto.getDepartmentDto().getId());
    Room room = entityValidationService.validateRoom(departmentRoomDto.getRoomDto().getId());
    departmentRoomOptional.ifPresent(departmentRoom -> {
      departmentRoom.setDepartment(department);
      departmentRoom.setRoom(room);
      ref.updatedDepartmentRoom = departmentRoomRepository.save(departmentRoom);
    });
    return DepartmentRoomTransformService.mapDepartmentRoomDto(ref.updatedDepartmentRoom, new DepartmentRoomDto());
  }

  @org.springframework.transaction.annotation.Transactional
  public void disableDepartmentRoom(String id) {
    Optional<DepartmentRoom> departmentRoomOptional = departmentRoomRepository.findById(id);
    if (departmentRoomOptional.isEmpty()) {
      throw new UserInformException(String.format("DepartmentRoom not found with id [%s]", id));
    }
    departmentRoomOptional.ifPresent(departmentRoom -> {
      departmentRoom.setEnabled(false);
      departmentRoomRepository.save(departmentRoom);
    });
  }

  @org.springframework.transaction.annotation.Transactional
  public void enableDepartmentRoom(String id) {
    Optional<DepartmentRoom> departmentRoomOptional = departmentRoomRepository.findById(id);
    if (departmentRoomOptional.isEmpty()) {
      throw new UserInformException(String.format("DepartmentRoom not found with id [%s]", id));
    }
    departmentRoomOptional.ifPresent(departmentRoom -> {
      departmentRoom.setEnabled(true);
      departmentRoomRepository.save(departmentRoom);
    });
  }

  @org.springframework.transaction.annotation.Transactional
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

  public Page<DepartmentRoomDto> searchWithDepartmentRoom(DepartmentRoomSearchDto departmentRoomSearchDto) {
    final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
    final QRoom qRoom = QRoom.room;
    final QDepartment qDepartment = QDepartment.department;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
    Predicate predicate = DepartmentRoomPredicateService.getDepartmentRoomSearchPredicate(departmentRoomSearchDto);
    Pageable pageable = PageRequest.of(departmentRoomSearchDto.getPage(), departmentRoomSearchDto.getSize());
    var departmentRoomList = query.from(qDepartmentRoom)
      .leftJoin(qDepartmentRoom.department, qDepartment).fetchJoin()
      .leftJoin(qDepartmentRoom.room, qRoom).fetchJoin()
      .where(predicate)
      .orderBy(qDepartmentRoom.createdBy.desc())
      .limit(departmentRoomSearchDto.getSize())
      .offset(departmentRoomSearchDto.getPage()).fetch();
    var departmentRoomDtoList = departmentRoomList.parallelStream().map(dr -> {
      var departmentRoomDto = TransformUtil.copyProp(dr, DepartmentRoomDto.class);
      var roomDto = TransformUtil.copyProp(dr.getRoom(), RoomDto.class);
      departmentRoomDto.setRoomDto(roomDto);
      var departmentDto = TransformUtil.copyProp(dr.getDepartment(), DepartmentDto.class);
      departmentRoomDto.setDepartmentDto(departmentDto);
      return departmentRoomDto;
    }).collect(Collectors.toList());
    return new PageImpl<>(departmentRoomDtoList, pageable, query.fetchCount());
  }

  public Page<DepartmentRoomProjection> getAllDepartmentRoomPage(DepartmentRoomSearchDto departmentRoomSearchDto) {
    final QDepartmentRoom dr = QDepartmentRoom.departmentRoom;
    final QRoom r = QRoom.room;
    final QDepartment d = QDepartment.department;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
    Predicate predicate = DepartmentRoomPredicateService.getDepartmentRoomSearchPredicate(departmentRoomSearchDto);
    Pageable pageable = PageRequest.of(departmentRoomSearchDto.getPage(), departmentRoomSearchDto.getSize());
    query.from(dr)
      .leftJoin(dr.department, d)
      .leftJoin(dr.room, r)
      .where(predicate)
      .orderBy(dr.createdBy.desc())
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset());
    List<DepartmentRoomProjection> departmentRoomProjectionList = query
      .select(new QDepartmentRoomProjection(dr.id, d.id, d.name,
        d.opd,
        d.ipd,
        d.dental,
        d.eye,
        d.emergency,
        d.therapy,
        d.radiology,
        d.pathology,
        d.laboratory,
        d.bloodBank,
        d.ot,
        d.icu,
        d.gynecology,
        d.telemedicine,
        d.other,
        d.defaultFlag,
        r.id, r.name, r.description, r.capacity, r.roomSize, r.floorName))
      .fetch();
    return new PageImpl<>(departmentRoomProjectionList, pageable, query.fetchCount());
  }

  public Page<DepartmentRoomProjection> getAllDepartmentRoomList(DepartmentRoomSearchDto departmentRoomSearchDto) {
    final QDepartmentRoom dr = QDepartmentRoom.departmentRoom;
    final QRoom r = QRoom.room;
    final QDepartment d = QDepartment.department;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);

    Predicate predicate = DepartmentRoomPredicateService.getDepartmentRoomSearchPredicate(departmentRoomSearchDto);

    List<DepartmentRoomProjection> departmentRoomProjectionList = query.from(dr)
      .leftJoin(dr.department, d)
      .leftJoin(dr.room, r)
      .where(predicate)
      .orderBy(dr.createdBy.desc())
      .select(new QDepartmentRoomProjection(
        dr.id,
        d.id,
        d.name,
        d.opd,
        d.ipd,
        d.dental,
        d.eye,
        d.emergency,
        d.therapy,
        d.radiology,
        d.pathology,
        d.laboratory,
        d.bloodBank,
        d.ot,
        d.icu,
        d.gynecology,
        d.telemedicine,
        d.other,
        d.defaultFlag,
        r.id, r.name, r.description, r.capacity, r.roomSize, r.floorName))
      .fetch();
    return new PageImpl<>(departmentRoomProjectionList);
  }

  public List<DepartmentRoomProjection> getByCurrentEmployeeId() {
    // why CAN_PRESCRIBE_IN_ROOM only?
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
      .select(new QDepartmentRoomProjection(dr.id,
        d.id,
        d.name,
        d.opd,
        d.ipd,
        d.dental,
        d.eye,
        d.emergency,
        d.therapy,
        d.radiology,
        d.pathology,
        d.laboratory,
        d.bloodBank,
        d.ot,
        d.icu,
        d.gynecology,
        d.telemedicine,
        d.other,
        d.defaultFlag,
        r.id, r.name, r.description, r.capacity, r.roomSize, r.floorName))
      .fetch();
  }

  public List<DepartmentRoomProjection> getAllByDepartmentId(String departmentId) {
    final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
    final QRoom qRoom = QRoom.room;
    final QDepartment qDepartment = QDepartment.department;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);

    return query.from(qDepartmentRoom)
      .leftJoin(qDepartmentRoom.room, qRoom)
      .leftJoin(qDepartmentRoom.department, qDepartment)
      .where(qDepartmentRoom.enabled.eq(true)
        .and(qRoom.enabled.eq(true))
        .and(qDepartment.enabled.eq(true))
        .and(qDepartmentRoom.departmentId.eq(departmentId)))
      .select(new QDepartmentRoomProjection(qDepartmentRoom.id,
        qDepartment.id,
        qDepartment.name,
        qDepartment.opd,
        qDepartment.ipd,
        qDepartment.dental,
        qDepartment.eye,
        qDepartment.emergency,
        qDepartment.therapy,
        qDepartment.radiology,
        qDepartment.pathology,
        qDepartment.laboratory,
        qDepartment.bloodBank,
        qDepartment.ot,
        qDepartment.icu,
        qDepartment.gynecology,
        qDepartment.telemedicine,
        qDepartment.other,
        qDepartment.defaultFlag,
        qRoom.id, qRoom.name, qRoom.description, qRoom.capacity, qRoom.roomSize, qRoom.floorName))
      .fetch();
  }

}
