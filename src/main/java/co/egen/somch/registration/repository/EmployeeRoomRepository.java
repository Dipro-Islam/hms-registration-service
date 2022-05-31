package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.EmployeeRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRoomRepository extends JpaRepository<EmployeeRoom, String>{

/*  @Query("SELECT new co.egen.somch.registration.dto.projection.EmployeeRoomProjection(er.id,e.id, e.username, e.email, e.designation, e.fullName," +
      " e.firstName, e.lastName, e.fatherName, e.motherName, r.id, r.name,r.description,r.capacity,r.size,r.floorName) "
      + " FROM EmployeeRoom er Left JOIN er.room r Left JOIN er.employee e "
      + " where er.enabled = true ")
  List<EmployeeRoomProjection> getAllEmployeeRoomList();*/

    Optional<EmployeeRoom> findByEmployeeIdAndRoomId(String employeeId, String roomId);

    List<EmployeeRoom> findAllByEmployeeIdAndEnabled(String employeeId, Boolean enabled);

}
