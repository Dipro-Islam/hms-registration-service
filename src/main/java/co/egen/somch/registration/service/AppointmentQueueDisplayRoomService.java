package co.egen.somch.registration.service;

import co.egen.somch.registration.controller.request_dto.AppointmentQueueDisplayRoomRequestDto;
import co.egen.somch.registration.controller.request_dto.AppointmentQueueDisplayRoomRequestSearchDto;
import co.egen.somch.registration.dto.projection.AppointmentQueueDisplayRoomProjection;
import co.egen.somch.registration.dto.projection.QAppointmentQueueDisplayRoomProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.AppointmentQueueDisplayRoomRepository;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.registration.service.predicate.AppointmentQueueDisplayRoomPredicateService.appointmentQueueDisplayRoomPredicateSearch;

@Service
@Slf4j
@RequiredArgsConstructor
public class AppointmentQueueDisplayRoomService {
  private final EntityManager entityManager;
  private final AppointmentQueueDisplayRoomRepository appointmentQueueDisplayRoomRepository;
  
  public Boolean saveAppointmentQueueDisplayRoom(AppointmentQueueDisplayRoomRequestDto appointmentQueueDisplayRoomRequestDto) {
    
    List<AppointmentQueueDisplayRoom> appointmentQueueDisplayRoomList = appointmentQueueDisplayRoomRequestDto.getRoomIdList().stream()
        .map(id -> new AppointmentQueueDisplayRoom()
            .setRoom(new Room(id))
            .setLookupDetail(new LookupDetail(appointmentQueueDisplayRoomRequestDto.getLookupDetailId())))
        .collect(Collectors.toList());
    
    List<AppointmentQueueDisplayRoom> saveAppointmentQueueDisplayRoomList = appointmentQueueDisplayRoomRepository.saveAll(appointmentQueueDisplayRoomList);
    return Objects.nonNull(saveAppointmentQueueDisplayRoomList) && !saveAppointmentQueueDisplayRoomList.isEmpty();
  }
  
  public List<AppointmentQueueDisplayRoomProjection> getDisplayRoomWithDepartment(AppointmentQueueDisplayRoomRequestSearchDto searchDto) {
    Predicate predicate = appointmentQueueDisplayRoomPredicateSearch(searchDto);
    final QLookupDetail ld = QLookupDetail.lookupDetail;
    final QAppointmentQueueDisplayRoom aqdr = QAppointmentQueueDisplayRoom.appointmentQueueDisplayRoom;
    final QRoom r = QRoom.room;
    final QDepartment d = QDepartment.department;
    final QDepartmentRoom dr = QDepartmentRoom.departmentRoom;
    final JPAQuery<AppointmentQueueDisplayRoomProjection> query = new JPAQuery<>(entityManager);
    
    query.from(ld)
        .leftJoin(ld.appointmentQueueDisplayRoomList, aqdr)
        .leftJoin(aqdr.room, r)
        .leftJoin(r.departmentRoomList, dr)
        .leftJoin(dr.department, d)
        .where(predicate)
        .where(r.enabled.eq(true))
        .where(d.enabled.eq(true));
    
    return query
        .select(new QAppointmentQueueDisplayRoomProjection(
            aqdr.id, d.id, d.name, r.id, r.name, ld.id, ld.name,
            ld.lookupEnumKey, ld.lookupEnumValue))
        .fetch();
  }
}
