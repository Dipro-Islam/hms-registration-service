package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.Room;
import co.egen.somch.registration.entity.User;
import co.egen.somch.registration.entity.EmployeeRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRoomRepository extends JpaRepository<EmployeeRoom, String>{

    /*List<EmployeeRoom> findAllByEmployeeAndStatus(User user, Integer status);
    Optional<EmployeeRoom> findFirstByEmployeeAndRoom(User user, Room room);
    Optional<EmployeeRoom> findByEmployeeIdAndRoomId(Long userId, Long roomId);*/
    
}
