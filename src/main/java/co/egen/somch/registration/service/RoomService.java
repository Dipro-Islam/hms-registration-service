package co.egen.somch.registration.service;


import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.registration.controller.request_dto.RoomSearchDto;
import co.egen.somch.registration.controller.request_dto.RoomWithDepartmentDto;
import co.egen.somch.common.dto.registration_service.*;

import co.egen.somch.registration.entity.*;
import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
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

  public RoomWithDepartmentDto saveRoom(RoomWithDepartmentDto roomWithDepartmentDto) {

    Room room = RoomTransformService.mapRoomFromRoomWithDepartmentDto(new Room(), roomWithDepartmentDto);
    var savedRoom = roomRepository.save(room);

    var roomDto = RoomTransformService.mapRoomDto(savedRoom, new RoomDto());
    var departmentList = roomWithDepartmentDto.getDepartmentList();

    if (null != departmentList && !departmentList.isEmpty()) {
      for (DepartmentDto departmentDto : departmentList) {
        departmentRoomService.save(DepartmentRoomDto.builder()
          .department(departmentDto).room(roomDto).build());
      }
    }
    roomWithDepartmentDto.setId(savedRoom.getId());
    return roomWithDepartmentDto;
  }

  public RoomWithDepartmentDto updateRoom(String id, RoomWithDepartmentDto roomWithDepartmentDto) {
    Room room = entityValidationService.validateRoom(id);

    room.setName(roomWithDepartmentDto.getName());
    room.setDescription(roomWithDepartmentDto.getDescription());
    room.setCapacity(roomWithDepartmentDto.getCapacity());
    room.setRoomSize(roomWithDepartmentDto.getRoomSize());
    room.setFloorId(roomWithDepartmentDto.getFloorId());
    room.setFloorName(roomWithDepartmentDto.getFloorName());
    room.setBuildingId(roomWithDepartmentDto.getBuildingId());
    room.setBuildingName(roomWithDepartmentDto.getBuildingName());
    room.setEnabled(roomWithDepartmentDto.getEnabled());
    var updatedRoom = roomRepository.save(room);
    var roomDto = RoomTransformService.mapRoomDto(updatedRoom, new RoomDto());

    var departmentList = roomWithDepartmentDto.getDepartmentList();
    var departmentRoomList = departmentRoomService.findAllDisabledAndNondisabledByRoomId(id);

    var saveList = departmentList.stream()
      .filter(
        dpt -> !departmentRoomList.stream().anyMatch(dr -> Objects.equals(dr.getDepartmentId(), dpt.getId()) && dr.getEnabled())
      )
      .collect(Collectors.toList());

    saveList.forEach(
      dpt -> {
        var departmentRoom = departmentRoomList.stream()
          .filter(dr -> Objects.equals(dr.getDepartmentId(), dpt.getId()))
          .findFirst();
        if (departmentRoom.isPresent()) {
          departmentRoomService.enableDepartmentRoom(departmentRoom.get().getId());
        } else {
          departmentRoomService.save(DepartmentRoomDto.builder().department(dpt).room(roomDto).build());
        }
      });

    var departmentRoomListT = departmentRoomList.stream()
      .filter(
        dr -> !departmentList.stream().anyMatch(dpt -> Objects.equals(dr.getDepartmentId(), dpt.getId())) && dr.getEnabled()
      )
      .collect(Collectors.toList());

    departmentRoomListT.forEach(
      dr -> {
        departmentRoomService.disableDepartmentRoom(dr.getId());
      });

    return roomWithDepartmentDto;
  }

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

  public Page<RoomWithDepartmentDto> getAllRoomWithDepartmentPage(RoomSearchDto roomSearchDto) {

    //todo department_room lj dept  lj room apply predicate get result
    // get first 10 room_id from result
    // then get those room
    Pageable pageable = PageRequest.of(roomSearchDto.getPage(), roomSearchDto.getSize());
    BooleanBuilder bb = RoomPredicateService.getAllRoomWithDepartmentListPredicate(roomSearchDto);

    final QRoom qRoom = QRoom.room;
    final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
    final QDepartment qDepartment = QDepartment.department;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);

    bb.and(qDepartmentRoom.enabled.eq(true));

    var departmentRoomList = query.from(qDepartmentRoom)
      .leftJoin(qDepartmentRoom.department, qDepartment).fetchJoin()
      .leftJoin(qDepartmentRoom.room, qRoom).fetchJoin()
      .where(bb).fetch();


    var roomWithDepartmentDtoList = departmentRoomList.parallelStream()
      .map(dr -> {
          var rwd = new RoomWithDepartmentDto();
          BeanUtils.copyProperties(dr.getRoom(), rwd);
          return rwd;
        }
      )
      .limit(10)
      .collect(Collectors.toList());

    return new PageImpl<>(roomWithDepartmentDtoList, pageable, roomWithDepartmentDtoList.size());


    /*var roomList = query.from(r)
      .distinct().setHint(QueryHints.PASS_DISTINCT_THROUGH, false)
      .leftJoin(r.departmentRoomList, dr).fetchJoin()
      .leftJoin(dr.department, d).fetchJoin()
      .where(predicate)
      .where(dr.enabled.eq(true)
        .or(dr.enabled.isNull())
      )
      .orderBy(r.createdDate.asc())
      .fetch();

    var resultList = roomList.stream()
      .map(room -> this.prepareRoomWithDepartmentDto(room))
      .collect(Collectors.toList());*/

    /*Predicate predicate = RoomPredicateService.roomPredicateSearch(roomSearchDto);
    Pageable pageable = PageRequest.of(roomSearchDto.getPage(), roomSearchDto.getSize());

    final QRoom qRoom = QRoom.room;
    final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
    final QDepartment qDepartment = QDepartment.department;
    final JPAQuery<Room> queryRoom = new JPAQuery<>(entityManager);
    final JPAQuery<DepartmentRoom> queryDepartmentRoom = new JPAQuery<>(entityManager);

    var roomList = queryRoom.from(qRoom)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .orderBy(qRoom.createdDate.asc())
      .fetch();
    var roomIdList = roomList.parallelStream().map(Room::getId).toList();

    BooleanBuilder bb = new BooleanBuilder();
    bb.and(qDepartmentRoom.roomId.in(roomIdList));
    bb.and(qDepartmentRoom.enabled.eq(true));
    if (CollectionUtils.isNotEmpty(roomSearchDto.getDepartmentIdList())) {
      bb.and(qDepartmentRoom.departmentId.in(roomSearchDto.getDepartmentIdList()));
    }
    var departmentRoomList = queryDepartmentRoom.from(qDepartmentRoom)
      .leftJoin(qDepartmentRoom.department, qDepartment).fetchJoin()
      .where(bb)
      .fetch();

    var roomWithDepartmentList = roomList.parallelStream()
      .map(room -> {
        var departmentRoomListTemp = departmentRoomList.parallelStream()
          .filter(departmentRoom -> Objects.equals(departmentRoom.getRoomId(), room.getId())).toList();
        room.setDepartmentRoomList(departmentRoomListTemp);
        return room;
      }).toList();

    var roomWithDepartmentDtoList = roomWithDepartmentList.parallelStream()
      .map(this::prepareRoomWithDepartmentDto)
      .toList();


*/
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
