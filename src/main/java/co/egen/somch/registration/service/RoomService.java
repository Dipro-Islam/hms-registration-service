package co.egen.somch.registration.service;


import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.dto.RoomDto;
import co.egen.somch.registration.entity.QRoom;
import co.egen.somch.registration.entity.Room;
import co.egen.somch.registration.repository.DepartmentRepository;
import co.egen.somch.registration.repository.RoomRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@Slf4j
@RequiredArgsConstructor
public class RoomService {

    private final EntityManager entityManager;
    private final RoomRepository roomRepository;
    private final DepartmentRepository departmentRepository;

    public RoomDto saveRoom(RoomDto roomDto) {
        Room room = new ModelMapper().map(roomDto, Room.class);
        Room roomDb = roomRepository.save(room);
        return  new ModelMapper().map(roomDb, RoomDto.class);
    }

    public RoomDto updateRoom(String id, RoomDto roomDto) {
        Optional<Room> roomOptional = roomRepository.findById(id);
        if (roomOptional.isEmpty()) {
            throw new NotFoundException(String.format("Room not found with id [%s]", id));
        }
        var ref = new Object() {
            Room updatedRoom;
        };
        roomOptional.ifPresent(room -> {
            room.setName(roomDto.getName());
            room.setDescription(roomDto.getDescription());
            room.setCapacity(roomDto.getCapacity());
            room.setSize(roomDto.getSize());
            room.setFloorName(roomDto.getFloorName());
            ref.updatedRoom = roomRepository.save(room);
        });
        return  new ModelMapper().map(ref.updatedRoom, RoomDto.class);
    }

    public void disableRoom(String id) {
        Optional<Room> roomOptional = roomRepository.findById(id);
        if (roomOptional.isEmpty()) {
            throw new NotFoundException(String.format("Room not found with id [%s]", id));
        }
        roomOptional.ifPresent(room -> {
            room.setEnabled(false);
            roomRepository.save(room);
        });
    }

    public RoomDto getRoomById(String id) throws Exception{
         Room room = roomRepository.findById(id).orElseThrow(()->new Exception("Room not found"));
        return  new ModelMapper().map(room, RoomDto.class);
    }

    public Page<RoomDto> getAllRoomPage(String searchTerm, Integer page, Integer size) {
        final QRoom room = QRoom.room;
        BooleanBuilder whereCondition = new BooleanBuilder();
        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(room.id.containsIgnoreCase(searchTerm));
            whereCondition.or(room.name.containsIgnoreCase(searchTerm));
        }
        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<Room> query = new JPAQuery<>(entityManager);
        query.from(room)
                .orderBy(room.name.asc())
                .where(
                    whereCondition.and(room.enabled.eq(true))
                )
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());
        List<Room> roomList = query.fetch();
        List<RoomDto> roomDtoList = roomList.stream()
            .map(rm -> new ModelMapper().map(rm, RoomDto.class))
            .collect(Collectors.toList());
        return new PageImpl<>(roomDtoList, pageable, query.fetchCount()) ;
    }

    public List<RoomDto> getAllRoomList() {
        return roomRepository.findAll().stream()
            .filter(o-> o.getEnabled().equals(true))
            .map(room -> new ModelMapper().map(room, RoomDto.class))
            .collect(Collectors.toList());
    }

/*    public List<RoomDto> getAllRoomByDepartmentId(String departmentId) {
         return roomRepository.findAllByDepartmentAndStatus(department, 1).stream()
                .map(room -> new ModelMapper().map(room, RoomDto.class))
                .collect(Collectors.toList());
    }*/
/*
    private Department validateDepartment(String departmentId) {
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Department not found with id [%s]", departmentId)));
    }*/

}
