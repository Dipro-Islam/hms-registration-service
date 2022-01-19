package co.egen.somch.registration.service;


import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.dto.RoomDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.QRoom;
import co.egen.somch.registration.entity.Room;
import co.egen.somch.registration.repository.DepartmentRepository;
import co.egen.somch.registration.repository.RoomRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;


@Service
@Slf4j
public class RoomService {

    private final EntityManager entityManager;
    private final RoomRepository roomRepository;
    private final DepartmentRepository departmentRepository;

    @Autowired
    public RoomService(EntityManager entityManager,
                       RoomRepository roomRepository,
                       DepartmentRepository departmentRepository) {
        this.entityManager = entityManager;
        this.roomRepository = roomRepository;
        this.departmentRepository = departmentRepository;
    }

    public Room saveRoom(RoomDto roomDto) {
        Room room = new ModelMapper().map(roomDto, Room.class);
        return roomRepository.save(room);
    }

    public RoomDto getRoomById(String id) throws Exception{
         /*Optional<Room> roomOptional = roomRepository.findByRoomUid(uid);
        if (!roomOptional.isPresent()) {
            throw new NotFoundException(String.format("Room not found with uid [%s]", uid));
        }
        return roomOptional.map(room -> new ModelMapper().map(room, RoomDto.class))
                .orElse(new RoomDto());*/
        Room room = roomRepository.findById(id).orElseThrow(()->new Exception("Room not found"));
        return  new ModelMapper().map(room, RoomDto.class);
    }
    
    public void updateRoom(String id, RoomDto roomDto) {
        Optional<Room> roomOptional = roomRepository.findById(id);
        if (!roomOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Room not found with id [%s]", id));
        }
        roomOptional.ifPresent(room -> {
            room.setName(roomDto.getRoomName() != null ? roomDto.getRoomName() : null);
            room.setDescription(roomDto.getRoomDescription() != null ? roomDto.getRoomDescription() : null);
            room.setCapacity(roomDto.getRoomCapacity() != null ? roomDto.getRoomCapacity() : null);
            room.setSize(room.getSize() != null ? roomDto.getSize() : null);
            room.setFloorName(roomDto.getFloorName() != null ? roomDto.getFloorName() : null);
            roomRepository.save(room);
        });
    }
    

    private Department validateDepartment(RoomDto roomDto) {
        String departmentId = roomDto.getDepartmentId();
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Department not found with id [%s]", departmentId)));
    }

    public void changeRoomStatus(String id) {
        Optional<Room> roomOptional = roomRepository.findById(id);
        if (!roomOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Room not found with id [%s]", id));
        }
        roomOptional.ifPresent(room -> {
            room.setEnabled(true);
            roomRepository.save(room);
        });
    }

    public List<RoomDto> getAllRoomsByDepartmentId(String departmentId) {
        /*Department department = validateDepartment(departmentId);
        return roomRepository.findAllByDepartmentAndStatus(department, 1).stream()
                .map(room -> new ModelMapper().map(room, RoomDto.class))
                .collect(Collectors.toList());*/
        return null;
    }

    public List<RoomDto> getAllRooms() {
        /*return roomRepository.findAllByStatus(1).stream()
                .map(room -> new ModelMapper().map(room, RoomDto.class))
                .collect(Collectors.toList());*/
        return null;
    }

    public Page<Room> getAllRooms(String searchTerm, int page, int size) {
        final QRoom room = QRoom.room;
        BooleanBuilder whereCondition = new BooleanBuilder();
        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(room.id.containsIgnoreCase(searchTerm));
            whereCondition.or(room.name.containsIgnoreCase(searchTerm));
            whereCondition.or(room.description.containsIgnoreCase(searchTerm));
        }
        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<Room> query = new JPAQuery<>(entityManager);
        query.from(room)
                .orderBy(room.name.asc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());
        return new PageImpl<>(query.fetch(), pageable, query.fetchCount()) ;
    }

    private Department validateDepartment(String departmentId) {
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Department not found with id [%s]", departmentId)));
    }

}
