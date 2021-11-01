package com.egen.hsms.registration.repository;

import com.egen.hsms.registration.dto.AppointedPatientSummary;
import com.egen.hsms.registration.dto.view.AppointedPatientView;
import com.egen.hsms.registration.dto.view.PatientAppointmentDto;
import com.egen.hsms.registration.dto.view.PatientQueueRoomStatusDto;
import com.egen.hsms.registration.entity.PatientAppointment;
import com.egen.hsms.registration.entity.QPatientAppointment;
import com.egen.hsms.registration.entity.Registration;
import com.querydsl.core.types.dsl.StringPath;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface PatientAppointmentRepository extends JpaRepository<PatientAppointment, Long>,
        QuerydslPredicateExecutor<PatientAppointment>, QuerydslBinderCustomizer<QPatientAppointment> {

    @Override
    default void customize(QuerydslBindings bindings, QPatientAppointment root) {
        bindings.bind(String.class).first((StringPath path, String value) -> path.containsIgnoreCase(value));
    }

    Optional<PatientAppointment> findByAppointmentUid(String appointmentId);

    @Query(value = "from PatientAppointment pa where pa.appointmentDate BETWEEN :startDate AND :endDate AND pa.department.id=:serviceUnitId AND pa.room.id=:roomId")
    List<PatientAppointment> getAllBetweenDateAndServiceUnitAndRoomId(@Param("startDate") Date startDate,
                                                       @Param("endDate") Date endDate,
                                                       @Param("serviceUnitId") Long serviceUnitId,
                                                       @Param("roomId") Long roomId);

    @Query(value = "select rm.room_name roomName, sum(case when ap.appoint_status = 1 then 1 else 0 end) inQueue,\n" +
            "       sum(case when ap.appoint_status = 3 then 1 else 0 end) prescribed\n" +
            " from ram_patappoint ap\n" +
            " join ssa_room rm on ap.room_pk_no=rm.room_pk_no\n" +
            " where date(ap.patapp_date)=CURRENT_DATE"+
            " group by rm.room_pk_no", nativeQuery = true)
    List<PatientQueueRoomStatusDto> getPatientQueueRoomStatus();

    @Query("select reg from PatientAppointment pa join Registration reg on pa.registration.id=reg.id join Room rm on pa.room.id=rm.id where date(pa.appointmentDate)=CURRENT_DATE and pa.status=1")
    Page<Registration> getAllAppointedPatientList(Pageable pageable);

    @Query(value = "select app.patient_pk_no appointmentId, app.patient_pk_no patientId, app.patient_uid patientUid,\n" +
            "       reg.patient_name patientName,app.patapp_uid appointmentUid,\n" +
            "       reg.age, reg.gender_txt gender, reg.mobile1 phoneNumber, ser.su_name serviceUnitName,\n" +
            "       date(app.patapp_date) appointmentDate\n" +
            "       from ram_patappoint app\n" +
            "join ram_registration reg on app.patient_pk_no=reg.patient_pk_no\n" +
            "join ssa_serviceunit ser on app.su_pk_no=ser.su_pk_no\n" +
            "where app.patapp_pk_no in (:ids)", nativeQuery = true)
    List<PatientAppointmentDto> getAppointedPatientList(List<Long> ids);


    @Query(value = "select app.patient_pk_no appointmentId, app.patient_pk_no patientId, app.patient_uid patientUid,\n" +
            "       reg.patient_name patientName,app.patapp_uid appointmentUid,\n" +
            "       reg.age, reg.gender_txt gender, reg.mobile1 phoneNumber, ser.su_name serviceUnitName,\n" +
            "       date(app.patapp_date) appointmentDate, app.su_pk_no serviceUnitId\n" +
            "       from ram_patappoint app\n" +
            "join ram_registration reg on app.patient_pk_no=reg.patient_pk_no\n" +
            "join ssa_serviceunit ser on app.su_pk_no=ser.su_pk_no\n" +
            "", nativeQuery = true)
    List<PatientAppointmentDto> getAppointedPatientListByStatus();
    
    @Query("SELECT new com.egen.hsms.registration.dto.AppointedPatientSummary(count(p), p.department.departmentName, p.room.roomUid) "
            + " FROM PatientAppointment p "
            + " where p.status = 1 and appointStatus=1 and date(p.appointmentDate)=CURRENT_DATE"
            + " GROUP BY p.department.departmentName, p.room.roomUid"
            + " ORDER BY p.department.departmentName, p.room.roomUid")
    List<AppointedPatientSummary> findAppointedPatientSummaryByDepartmentAndRoom();
    
    
    @Query(value = "SELECT p from PatientAppointment p where p.status=1 and p.roomId in (:roomIdList) and p.appointmentDate BETWEEN :startDate AND :endDate")
    List<PatientAppointment> findAppointedByRoomIdList(Date startDate, Date endDate, List<Long> roomIdList);
    
    @Query(value = "SELECT new com.egen.hsms.registration.dto.view.AppointedPatientView" +
        "(p.id,p.appointmentUid, p.appointmentDate,p.appointStatus, r.id, r.patientUid, r.patientName) " +
        " FROM PatientAppointment p " +
        " left join p.registration r" +
        " where p.roomId=:roomId and p.appointmentDate BETWEEN :startDate AND :endDate and p.appointStatus=:appointmentStatus")
    List<AppointedPatientView> findAppointedByRoomId(Date startDate, Date endDate, Long roomId, Integer appointmentStatus);
    
  
}
