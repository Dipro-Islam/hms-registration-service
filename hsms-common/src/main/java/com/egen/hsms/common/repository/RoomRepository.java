package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.entity.Room;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    Optional<Room> findByRoomUid(String uid);
    
    List<Room> findAllByStatus(Integer status);
    
    Page<Room> findAllByStatus(Integer status, Pageable pageable);
    
    List<Room> findAllByDepartmentId(Long id);
    
    List<Room> findAllByDepartmentAndStatus(Department department, Integer status);
    
}
