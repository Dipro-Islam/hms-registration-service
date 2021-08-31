package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    Optional<Room> findByRoomUid(String uid);
    List<Room> findAllByStatus(Integer status);
    List<Room> findAllByServiceUnitId(Long id);
    List<Room> findAllByServiceUnitIdAndStatus(Long id, Integer status);
}
