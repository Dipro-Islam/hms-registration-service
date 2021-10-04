package com.egen.hsms.registration.repository;

import com.egen.hsms.registration.dto.PatientQueueRoomStatusDto;
import com.egen.hsms.registration.entity.PatientAppointment;
import com.egen.hsms.registration.entity.Registration;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientAppointmentRepository
        extends JpaRepository<PatientAppointment, Long> {


    Optional<PatientAppointment> findByAppointmentUid(String appointmentId);


    @Query(value = "select rm.room_name roomName, sum(case when ap.status = 1 then 1 else 0 end) inQueue,\n" +
            "       sum(case when ap.status > 1 then 1 else 0 end) prescribed\n" +
            "from ram_patappoint ap\n" +
            "join ssa_room rm on ap.room_pk_no=rm.room_pk_no\n" +
            "group by rm.room_pk_no", nativeQuery = true)
    List<PatientQueueRoomStatusDto> getPatientQueueRoomStatus();


    @Query("select reg from PatientAppointment pa join Registration reg on pa.patientId=reg.id join Room rm on pa.roomId=rm.id")
    List<Registration> getAllAppointedPatientList(Pageable pageable);



}
