package co.egen.somch.registration.service;

import co.egen.somch.registration.controller.request_dto.AppointmentQueueDisplayDoctorSearchDto;
import co.egen.somch.registration.controller.request_dto.AppointmentQueueDisplayRoomRequestDto;
import co.egen.somch.registration.controller.request_dto.AppointmentQueueDisplayRoomRequestSearchDto;
import co.egen.somch.registration.dto.AppointmentQueueDisplayDoctorDto;
import co.egen.somch.registration.dto.projection.AppointmentQueueDisplayRoomProjection;
import co.egen.somch.registration.dto.projection.QAppointmentQueueDisplayRoomProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.AppointmentQueueDisplayDoctorRepository;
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
public class AppointmentQueueDisplayDoctorService {

  private final EntityManager entityManager;
  private final AppointmentQueueDisplayDoctorRepository appointmentQueueDisplayDoctorRepository;

  @org.springframework.transaction.annotation.Transactional
  public Boolean save(AppointmentQueueDisplayDoctorDto appointmentQueueDisplayDoctorDto) {
    return true;
  }

  @org.springframework.transaction.annotation.Transactional
  public Boolean update(AppointmentQueueDisplayDoctorDto appointmentQueueDisplayDoctorDto) {
    return true;
  }

  public List<AppointmentQueueDisplayDoctorDto> search(AppointmentQueueDisplayDoctorSearchDto appointmentQueueDisplayDoctorSearchDto) {
    final QAppointmentQueueDisplayDoctor qAppointmentQueueDisplayDoctor = QAppointmentQueueDisplayDoctor.appointmentQueueDisplayDoctor;
    final JPAQuery<AppointmentQueueDisplayDoctor> query = new JPAQuery<>(entityManager);
    var t = query.from(qAppointmentQueueDisplayDoctor)
      .where(qAppointmentQueueDisplayDoctor.enabled.eq(true)).fetch();
    return t.parallelStream().map(e -> new AppointmentQueueDisplayDoctorDto()).collect(Collectors.toList());

  }
}
