package com.egen.hsms.registration.repository;

import com.egen.hsms.registration.entity.DoctorRoomLog;
import com.egen.hsms.registration.entity.PatientAppointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.Optional;

@Repository
public interface DoctorRoomLogRepository extends JpaRepository<DoctorRoomLog, BigInteger>,QuerydslPredicateExecutor<PatientAppointment> {

    Optional<DoctorRoomLog> findById(BigInteger id);
    
    @Query("select l from DoctorRoomLog l where l.userId=:userId and l.departmentId=:departmentid and l.roomId=:roomId and date(l.createdDate) = CURRENT_DATE")
    DoctorRoomLog findCurrentUserLog(Long userId,Long departmentid,Long roomId);
  
}
