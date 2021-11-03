package com.egen.hsms.registration.repository;

import com.egen.hsms.common.entity.DoctorVisitLog;
import com.egen.hsms.registration.entity.PatientAppointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.Optional;

@Repository
public interface DoctorRoomLogRepository extends JpaRepository<DoctorVisitLog, BigInteger>,QuerydslPredicateExecutor<PatientAppointment> {

    Optional<DoctorVisitLog> findById(BigInteger id);
    
    @Query("select l from DoctorVisitLog l where l.user.id=:userId and l.department.id=:departmentid " +
        "and l.room.id=:roomId and date(l.createdDate) = CURRENT_DATE")
    DoctorVisitLog findCurrentUserLog(Long userId,Long departmentid,Long roomId);
  
    @Query("select l from DoctorVisitLog l where l.user.id=:userId " +
        "and l.room.id=:roomId and date(l.createdDate) = CURRENT_DATE")
    Optional<DoctorVisitLog> findByUserIdAndRoomId(Long userId, Long roomId);
  
}
