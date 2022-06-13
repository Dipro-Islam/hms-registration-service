package co.egen.somch.registration.service;

import co.egen.somch.registration.controller.request_dto.AppointmentQueueDisplayRoomRequestDto;
import co.egen.somch.registration.dto.AppointmentQueueDisplayRoomDto;
import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.dto.RoomDto;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.AppointmentQueueDisplayRoomRepository;
import co.egen.somch.registration.repository.DepartmentRoomRepository;
import co.egen.somch.registration.repository.LookupDetailRepository;
import co.egen.somch.registration.repository.RoomRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import static co.egen.somch.registration.service.transform.DepartmentTransformService.mapDepartmentDto;
import static co.egen.somch.registration.service.transform.RoomTransformService.mapRoomDto;

@Service
@Slf4j
@RequiredArgsConstructor
public class AppointmentQueueDisplayRoomService {
  private final EntityManager entityManager;
  private final AppointmentQueueDisplayRoomRepository appointmentQueueDisplayRoomRepository;
  private final RoomRepository roomRepository;
  private final LookupDetailRepository lookupDetailRepository;
  private final DepartmentRoomRepository departmentRoomRepository;
  private final EntityValidationService entityValidationService;
  private final ModelMapper modelMapper;

  public Boolean saveAppointmentQueueDisplayRoom(AppointmentQueueDisplayRoomRequestDto appointmentQueueDisplayRoomRequestDto) {

    List<AppointmentQueueDisplayRoom> appointmentQueueDisplayRoomList = appointmentQueueDisplayRoomRequestDto.getRoomIdList().stream()
        .map(id -> new AppointmentQueueDisplayRoom()
            .setRoom(new Room(id))
            .setLookupDetail(new LookupDetail(appointmentQueueDisplayRoomRequestDto.getLookupDetailId())))
        .collect(Collectors.toList());

    List<AppointmentQueueDisplayRoom> saveAppointmentQueueDisplayRoomList = appointmentQueueDisplayRoomRepository.saveAll(appointmentQueueDisplayRoomList);
    return Objects.nonNull(saveAppointmentQueueDisplayRoomList) && !saveAppointmentQueueDisplayRoomList.isEmpty();

//    final QRoom qRoom = QRoom.room;
//    final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
//    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
//    List<DepartmentRoom> departmentRoomList = query.from(qDepartmentRoom)
//        .innerJoin(qDepartmentRoom.room, qRoom).fetchJoin()
//        .where(qRoom.id.in(appointmentQueueDisplayRoomRequestDto.getRoomIdList())
//            .and(qRoom.enabled.eq(true)))
//        .fetch();
//
//
//    List<AppointmentQueueDisplayRoomDto> appointmentQueueDisplayRoomDtoList = new ArrayList<>();
//
//    List<AppointmentQueueDisplayRoomDto> result = saveAppointmentQueueDisplayRoomList.stream().map(appointmentQueueDisplayRoom -> {
//      AppointmentQueueDisplayRoomDto data;
//      for (DepartmentRoom departmentRoom : departmentRoomList) {
//        if (appointmentQueueDisplayRoom.getRoom().getId().equals(departmentRoom.getRoom().getId())) {
//          data = AppointmentQueueDisplayRoomDto.builder()
//              .id(appointmentQueueDisplayRoom.getId())
//              .roomId(appointmentQueueDisplayRoom.getRoomId())
//              .roomDto(mapRoomDto(appointmentQueueDisplayRoom.getRoom(), new RoomDto()))
//              .lookupDetailId(appointmentQueueDisplayRoom.getLookupDetailId())
//              .departmentId(departmentRoom.getDepartmentId())
//              .departmentDto(mapDepartmentDto(departmentRoom.getDepartment(), new DepartmentDto()))
//              .build();
//        }
//      }
//      return data;
//    }).collect(Collectors.toList());



//    final QLookupDetail qLookupDetail = QLookupDetail.lookupDetail;
//    final QAppointmentQueueDisplayRoom qAppointmentQueueDisplayRoom = QAppointmentQueueDisplayRoom.appointmentQueueDisplayRoom;
//    final QRoom qRoom = QRoom.room;
//    final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
//    final QDepartment qDepartment = QDepartment.department;
//    final JPAQuery<AppointmentQueueDisplayRoomDto> query = new JPAQuery<>(entityManager);
//
//    return query.from(qAppointmentQueueDisplayRoom)
//        .leftJoin(qAppointmentQueueDisplayRoom.lookupDetail, qLookupDetail).fetchJoin()
//        .leftJoin(qAppointmentQueueDisplayRoom.room, qRoom).fetchJoin()
//        .leftJoin(qDepartmentRoom.room, qRoom).fetchJoin()
//        .leftJoin(qDepartmentRoom.department, qDepartment).fetchJoin()
//        .where(qLookupDetail.id.eq(appointmentQueueDisplayRoomRequestDto.getLookupDetailId())
//            .and(qRoom.id.in(appointmentQueueDisplayRoomRequestDto.getRoomIdList())))
//        .fetch();
  }

  public List<AppointmentQueueDisplayRoomDto> getDisplayRoomWithDepartment() {
    final QLookupDetail qLookupDetail = QLookupDetail.lookupDetail;
    final QAppointmentQueueDisplayRoom qAppointmentQueueDisplayRoom = QAppointmentQueueDisplayRoom.appointmentQueueDisplayRoom;
    final QRoom qRoom = QRoom.room;
    final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
    final JPAQuery<Department> query = new JPAQuery<>(entityManager);


    //ld1, tv1, r1, room101, d1 , dept1
    //ld1, tv1, r2, room102, d1 , dept1
    //ld1, tv1, r3, room103, d1 , dept1

    //todo make a projection by QQueueDisplayRoom
    var departmentList = query.from(qAppointmentQueueDisplayRoom)
        .leftJoin(qAppointmentQueueDisplayRoom.room, qRoom)

        .fetch();

    return null;
  }


}
