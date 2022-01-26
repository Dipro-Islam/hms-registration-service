package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.EmployeeRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRoomRepository extends JpaRepository<EmployeeRoom, String>{

    /*List<EmployeeRoom> findAllByEmployeeAndStatus(Patient user, Integer status);
    Optional<EmployeeRoom> findFirstByEmployeeAndRoom(Patient user, Room room);
    Optional<EmployeeRoom> findByEmployeeIdAndRoomId(Long userId, Long roomId);*/
    
}
