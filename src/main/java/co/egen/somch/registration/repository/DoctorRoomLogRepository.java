package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.DoctorRoomLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.Optional;

@Repository
public interface DoctorRoomLogRepository extends JpaRepository<DoctorRoomLog, String>{

    /*Optional<DoctorRoomLog> findById(BigInteger id);
    
    @Query("select l from DoctorRoomLog l where l.user.id=:userId and l.department.id=:departmentid " +
        "and l.room.id=:roomId and date(l.createdDate) = CURRENT_DATE")
    DoctorRoomLog findCurrentUserLog(Long userId, Long departmentid, Long roomId);
  
    @Query("select l from DoctorRoomLog l where l.user.id=:userId " +
        "and l.room.id=:roomId and date(l.createdDate) = CURRENT_DATE")
    Optional<DoctorRoomLog> findByUserIdAndRoomId(Long userId, Long roomId);*/
  
}
