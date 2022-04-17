package co.egen.somch.registration.service;


import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.controller.request_dto.RoomSearchDto;
import co.egen.somch.registration.controller.request_dto.RoomWithDepartmentDto;
import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.dto.DepartmentRoomDto;
import co.egen.somch.registration.dto.RoomDto;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.enums.EmployeeTypeEnum;
import co.egen.somch.registration.repository.RoomRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.transform.RoomTransformService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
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
    room.setSize(roomWithDepartmentDto.getSize());
    room.setFloorId(roomWithDepartmentDto.getFloorId());
    room.setFloorName(roomWithDepartmentDto.getFloorName());
    room.setBuildingId(roomWithDepartmentDto.getBuildingId());
    room.setBuildingName(roomWithDepartmentDto.getBuildingName());
    var updatedRoom = roomRepository.save(room);
    var roomDto = RoomTransformService.mapRoomDto(updatedRoom, new RoomDto());

    //todo: need to rewrite when department new add and old one delete

    departmentRoomService.disableAllByRoomId(updatedRoom.getId());
    var departmentList = roomWithDepartmentDto.getDepartmentList();

    if (null != departmentList && !departmentList.isEmpty()) {
      for (DepartmentDto departmentDto : departmentList) {
        departmentRoomService.save(DepartmentRoomDto.builder()
          .department(departmentDto).room(roomDto).build());
      }
    }
    return roomWithDepartmentDto;
  }

  public void disableRoom(String id) {
    Optional<Room> roomOptional = roomRepository.findById(id);
    if (roomOptional.isEmpty()) {
      throw new NotFoundException(String.format("Room not found with id [%s]", id));
    }
    roomOptional.ifPresent(room -> {
      room.setEnabled(false);
      roomRepository.save(room);
    });
    departmentRoomService.disableAllByRoomId(roomOptional.get().getId());
  }

  public RoomDto getRoomById(String id) {
    Room room = roomRepository.findById(id).orElseThrow(
      () -> new NotFoundException(String.format("Room not found with id [%s]", id)));
    return RoomTransformService.mapRoomDto(room, new RoomDto());
  }

  public Page<RoomDto> getAllRoomPage(RoomSearchDto roomSearchDto) {
    final QRoom room = QRoom.room;
    BooleanBuilder whereCondition = new BooleanBuilder();
    if (!StringUtils.isEmpty(roomSearchDto.getSearchTerm())) {
      whereCondition.or(room.id.containsIgnoreCase(roomSearchDto.getSearchTerm()));
      whereCondition.or(room.name.containsIgnoreCase(roomSearchDto.getSearchTerm()));
      whereCondition.or(room.floorName.containsIgnoreCase(roomSearchDto.getSearchTerm()));
    }
    Pageable pageable = PageRequest.of(roomSearchDto.getPage(), roomSearchDto.getSize());
    final JPAQuery<Room> query = new JPAQuery<>(entityManager);
    query.from(room)
      .orderBy(room.name.asc())
      .where(
        whereCondition.and(room.enabled.eq(true))
      )
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset());
    List<Room> roomList = query.fetch();
    List<RoomDto> roomDtoList = roomList.stream()
      .map(rm -> RoomTransformService.mapRoomDto(rm, new RoomDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(roomDtoList, pageable, query.fetchCount());
  }

  public Page<RoomDto> getAllRoomList() {
    List<RoomDto> roomDtoList = roomRepository.findAll().stream()
      .filter(o -> Objects.requireNonNullElse(o.getEnabled(), true))
      .map(room -> RoomTransformService.mapRoomDto(room, new RoomDto()))
      .collect(Collectors.toList());
    return new PageImpl<>(roomDtoList);
  }

  public List<RoomDto> getAllRoomByDepartmentId(String departmentId) {
    entityValidationService.validateDepartment(departmentId);
    final QDepartmentRoom dr = QDepartmentRoom.departmentRoom;
    final QRoom r = QRoom.room;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);

    return query.from(dr)
      .leftJoin(dr.room, r)
      .where(
        dr.enabled.eq(true)
          .and(dr.departmentId.eq(departmentId))
      )
      .fetch()
      .stream()
      .map(drm -> {
        var roomDto = new RoomDto();
        BeanUtils.copyProperties(drm.getRoom(), roomDto);
        return roomDto;
      }).collect(Collectors.toList());
  }


  public List<RoomDto> getRoomListByEmployeeIdAndType(String employeeId, String employeeType) {
    entityValidationService.validateEmployee(employeeId);
    final QEmployeeRoom er = QEmployeeRoom.employeeRoom;
    final QRoom r = QRoom.room;
    final JPAQuery<EmployeeRoom> query = new JPAQuery<>(entityManager);

    return query.from(er)
      .leftJoin(er.room, r)
      .where(
        er.enabled.eq(true)
          .and(er.employeeId.eq(employeeId))
          .and(er.employee.employeeTypeEnumKey.eq(EmployeeTypeEnum.valueOf(employeeType)))
      )
      .fetch()
      .stream()
      .map(erm -> {
        var roomDto = new RoomDto();
        BeanUtils.copyProperties(erm.getRoom(), roomDto);
        return roomDto;
      }).collect(Collectors.toList());
  }
}
