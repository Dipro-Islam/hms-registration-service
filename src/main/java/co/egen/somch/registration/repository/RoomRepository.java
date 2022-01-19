package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.Room;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import co.egen.somch.registration.dto.projection.DoctorRoomProjection;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface RoomRepository extends JpaRepository<Room, String> {

    /*Optional<Room> findByRoomUid(String uid);
    
    List<Room> findAllByStatus(Integer status);
    
    Page<Room> findAllByStatus(Integer status, Pageable pageable);
    
    List<Room> findAllByDepartmentId(Long id);
    
    List<Room> findAllByIdAndDepartmentAndStatus(Long id, Department department, Integer status);
    
    List<Room> findAllByDepartmentAndStatus(Department department, Integer status);
    
    @Query("SELECT new co.egen.registration.dto.projection.DoctorRoomProjection(r.id,d.id,r.roomUid, r.roomName, " +
        " d.departmentName, dv.fullName, dv.state) "
            + " FROM Room r Left JOIN DoctorRoomLog dv on r.id = dv.room.id and date(dv.createdDate)=CURRENT_DATE"
            + " Left JOIN Department d on r.department.id = d.id"
            + " where r.status = 1 and r.roomUid IN (:rooms)"
            + " ORDER BY r.department.departmentName")
    List<DoctorRoomProjection> findAllRoomWithAssignDoctor(@Param("rooms") Set<String> rooms);
    
    List<Room> findByRoomUidIn(Set<String> roomUidList);*/
}
