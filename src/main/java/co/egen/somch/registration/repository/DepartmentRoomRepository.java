package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.DepartmentRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRoomRepository extends JpaRepository<DepartmentRoom, String>{

  List<DepartmentRoom> findAllByRoomId(String RoomId);

}
