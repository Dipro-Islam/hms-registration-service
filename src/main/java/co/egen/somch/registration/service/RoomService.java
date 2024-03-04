package co.egen.somch.registration.service;


import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.utill.TransformUtil;
import co.egen.somch.registration.controller.request_dto.RoomSearchDto;
import co.egen.somch.registration.controller.request_dto.RoomWithDepartmentDto;
import co.egen.somch.common.dto.registration_service.*;

import co.egen.somch.registration.entity.*;
import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import co.egen.somch.registration.repository.DepartmentRoomRepository;
import co.egen.somch.registration.repository.RoomRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.RoomPredicateService;
import co.egen.somch.registration.service.transform.RoomTransformService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.hibernate.annotations.QueryHints;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;


@Service
@Slf4j
@RequiredArgsConstructor
public class RoomService {

  private final EntityManager entityManager;
  private final RoomRepository roomRepository;
  private final EntityValidationService entityValidationService;
  private final DepartmentRoomService departmentRoomService;
  private final DepartmentRoomRepository departmentRoomRepository;

  @org.springframework.transaction.annotation.Transactional
  public Boolean saveRoom(List<DepartmentRoomDto> departmentRoomDtoList) {
    var departmentIdList = departmentRoomDtoList.stream().map(e -> e.getDepartmentDto().getId()).collect(Collectors.toList());
    final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
    final QRoom qRoom = QRoom.room;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
    var departmentRoomListFromDb = query.from(qDepartmentRoom)
      .leftJoin(qDepartmentRoom.room, qRoom).fetchJoin()
      .where(qDepartmentRoom.department.id.in(departmentIdList)).fetch();
    var t = departmentRoomListFromDb.stream().anyMatch(drDb ->
      departmentRoomDtoList.stream().anyMatch(drDto ->
        drDb.getDepartmentId().equals(drDto.getDepartmentDto().getId()) &&
          drDb.getRoom().getName().equalsIgnoreCase(drDto.getRoomDto().getName())));
    if (t) throw new UserInformException("Room name already exist in one of the departments");
    var room = TransformUtil.copyProp(departmentRoomDtoList.get(0).getRoomDto(), Room.class);
    var savedRoom = roomRepository.save(room);
    var departmentRoomList = departmentRoomDtoList.stream().map(departmentRoomDto -> {
      var dr = TransformUtil.copyProp(departmentRoomDto, DepartmentRoom.class);
      dr.setDepartment(new Department(departmentRoomDto.getDepartmentId()));
      dr.setRoom(savedRoom);
      return dr;
    }).collect(Collectors.toList());
    departmentRoomRepository.saveAll(departmentRoomList);
    return true;
  }

  @org.springframework.transaction.annotation.Transactional
  public Boolean updateRoom(List<DepartmentRoomDto> departmentRoomDtoList) {
    var departmentIdList = departmentRoomDtoList.stream().map(e -> e.getDepartmentDto().getId())
      .collect(Collectors.toList());
    final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
    final QRoom qRoom = QRoom.room;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
    var departmentRoomListFromDb = query.from(qDepartmentRoom)
      .leftJoin(qDepartmentRoom.room, qRoom).fetchJoin()
      .where(qDepartmentRoom.department.id.in(departmentIdList)).fetch();

    /*var t = departmentRoomListFromDb.stream().anyMatch(drDb ->
      departmentRoomDtoList.stream().anyMatch(drDto ->
        drDb.getDepartmentId().equals(drDto.getDepartmentDto().getId()) &&
          drDb.getRoom().getName().equalsIgnoreCase(drDto.getRoomDto().getName())));
    if (t) throw new UserInformException("Room name already exist in one of the departments");*/
    var room = TransformUtil.copyProp(departmentRoomDtoList.get(0).getRoomDto(), Room.class);
    var updatedRoom = roomRepository.save(room);
    List<DepartmentRoom> departmentRoomListForSave = departmentRoomDtoList.stream()
      .filter(e -> e.getId().startsWith("Temp###"))
      .map(departmentRoomDto -> {
        var dr = TransformUtil.copyProp(departmentRoomDto, DepartmentRoom.class);
        dr.setDepartment(new Department(departmentRoomDto.getDepartmentId()));
        dr.setRoom(updatedRoom);
        return dr;
      }).collect(Collectors.toList());
    var departmentRoomListForDelete = departmentRoomDtoList.stream()
      .filter(e -> !e.getId().startsWith("Temp###") && e.getEnabled().equals(false))
      .map(departmentRoomDto -> TransformUtil.copyProp(departmentRoomDto, DepartmentRoom.class))
      .collect(Collectors.toList());

    //if (true) throw new UserInformException("");
     departmentRoomRepository.saveAll(departmentRoomListForSave);
     departmentRoomRepository.deleteAll(departmentRoomListForDelete);
    return true;
  }

  @org.springframework.transaction.annotation.Transactional
  public void disableRoom(String id) {
    Optional<Room> roomOptional = roomRepository.findById(id);
    if (roomOptional.isEmpty()) {
      throw new UserInformException(String.format("Room not found with id [%s]", id));
    }
    roomOptional.ifPresent(room -> {
      room.setEnabled(false);
      roomRepository.save(room);
    });
    departmentRoomService.disableAllByRoomId(roomOptional.get().getId());
  }

  public RoomDto getRoomById(String id) {
    Room room = roomRepository.findById(id).orElseThrow(
      () -> new UserInformException(String.format("Room not found with id [%s]", id)));
    return RoomTransformService.mapRoomDto(room, new RoomDto());
  }

  public Page<RoomDto> getAllRoomPage(RoomSearchDto roomSearchDto) {
    Predicate predicate = RoomPredicateService.roomPredicateSearch(roomSearchDto);
    Pageable pageable = PageRequest.of(roomSearchDto.getPage(), roomSearchDto.getSize());
    final QRoom room = QRoom.room;
    final JPAQuery<Room> query = new JPAQuery<>(entityManager);
    query.from(room)
      .orderBy(room.name.asc())
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset());
    List<Room> roomList = query.fetch();
    List<RoomDto> roomDtoList = roomList.stream()
      .map(rm -> RoomTransformService.mapRoomDto(rm, new RoomDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(roomDtoList, pageable, query.fetchCount());
  }

  public Page<RoomDto> getAllRoomList(RoomSearchDto roomSearchDto) {
    Predicate predicate = RoomPredicateService.roomPredicateSearch(roomSearchDto);
    var resultList = StreamSupport.stream(
        roomRepository.findAll(predicate).spliterator(), false
      )
      .map(room -> RoomTransformService.mapRoomDto(room, new RoomDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  public Page<DepartmentRoomDto> getDepartmentRoomDtoPage(RoomSearchDto roomSearchDto) {
    Pageable pageable = PageRequest.of(roomSearchDto.getPage(), roomSearchDto.getSize());
    BooleanBuilder bb = RoomPredicateService.getAllRoomWithDepartmentListPredicate(roomSearchDto);
    final QRoom qRoom = QRoom.room;
    final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
    final QDepartment qDepartment = QDepartment.department;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
    bb.and(qDepartmentRoom.enabled.eq(true));
    var q = query.from(qDepartmentRoom)
      .leftJoin(qDepartmentRoom.department, qDepartment).fetchJoin()
      .leftJoin(qDepartmentRoom.room, qRoom).fetchJoin()
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .orderBy(qDepartmentRoom.createdDate.desc())
      .where(bb);
    var departmentRoomList = q.fetch();
    var departmentRoomDroList = departmentRoomList.parallelStream()
      .map(departmentRoom -> {
        var departmentRoomDto = TransformUtil.copyProp(departmentRoom, DepartmentRoomDto.class);
        var roomDto = TransformUtil.copyProp(departmentRoom.getRoom(), RoomDto.class);
        var departmentDto = TransformUtil.copyProp(departmentRoom.getDepartment(), DepartmentDto.class);
        departmentRoomDto.setRoomDto(roomDto);
        departmentRoomDto.setDepartmentDto(departmentDto);
        return departmentRoomDto;
      })
      .collect(Collectors.toList());
    return new PageImpl<>(departmentRoomDroList, pageable, q.fetchCount());
  }

  public List<RoomDto> getAllRoomByDepartmentId(String departmentId) {
    entityValidationService.validateDepartment(departmentId);
    final QDepartmentRoom dr = QDepartmentRoom.departmentRoom;
    final QRoom r = QRoom.room;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);

    return query.from(dr)
      .leftJoin(dr.room, r).fetchJoin()
      .where(
        dr.enabled.eq(true)
          .and(dr.departmentId.eq(departmentId))
      )
      .fetch()
      .stream()
      .map(drm -> {
        RoomDto roomDto = RoomTransformService.mapRoomDto(drm.getRoom(), new RoomDto());
        return roomDto;
      }).collect(Collectors.toList());
  }

}
