package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.RoomDto;
import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.entity.LookupList;
import com.egen.hsms.common.entity.QRoom;
import com.egen.hsms.common.entity.Room;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.DepartmentRepository;
import com.egen.hsms.common.repository.LookupListRepository;
import com.egen.hsms.common.repository.RoomRepository;
import com.egen.hsms.common.repository.RoomViewRepository;
import com.egen.hsms.common.utill.RandomStringGenerator;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@Transactional
public class RoomService {

    private final EntityManager entityManager;
    private final RoomRepository roomRepository;
    private final RoomViewRepository roomViewRepository;
    private final LookupListRepository lookupListRepository;
    private final DepartmentRepository departmentRepository;

    @Autowired
    public RoomService(EntityManager entityManager,
                       RoomRepository roomRepository,
                       LookupListRepository lookupListRepository,
                       DepartmentRepository departmentRepository,
                       RoomViewRepository roomViewRepository) {
        this.entityManager = entityManager;
        this.roomRepository = roomRepository;
        this.lookupListRepository = lookupListRepository;
        this.departmentRepository = departmentRepository;
        this.roomViewRepository = roomViewRepository;
    }


    public void createNewRoom(RoomDto roomDto) {

        Room room = new ModelMapper().map(roomDto, Room.class);
        room.setDepartment(validateDepartment(roomDto));
        room = roomRepository.save(room);
        room.setRoomUid(RandomStringGenerator.uid(room.getId()));
        roomRepository.save(room);
    }

    public RoomDto getRoomById(Long id) throws Exception{

        Room room = roomRepository.findById(id).orElseThrow(()->new Exception("Room not found"));
        return  new ModelMapper().map(room, RoomDto.class);
        
    }


    public RoomDto getRoomByUid(String uid) {

        Optional<Room> roomOptional = roomRepository.findByRoomUid(uid);
        if (!roomOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Room not found with uid [%s]", uid));
        }
        return roomOptional.map(room -> new ModelMapper().map(room, RoomDto.class))
                .orElse(new RoomDto());

    }


    public void updateRoom(Long id, RoomDto roomDto) {

        Optional<Room> roomOptional = roomRepository.findById(id);
        if (!roomOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Room not found with id [%s]", id));
        }

        roomOptional.ifPresent(room -> {
            room.setRoomName(roomDto.getRoomName() != null ?
                    roomDto.getRoomName() : null);
            room.setRoomDescription(roomDto.getRoomDescription() != null ?
                    roomDto.getRoomDescription() : null);
            room.setFloorLookupListId(roomDto.getFloorLookupListId() != null ?
                    validateRoom(roomDto).getId() : null);
            room.setRoomCapacity(roomDto.getRoomCapacity() != null ?
                    roomDto.getRoomCapacity() : null);
            room.setSize(room.getSize() != null ?
                    roomDto.getSize() : null);
            room.setDepartment(validateDepartment(roomDto));
            room.setWaitingRoomDisplay(roomDto.getWaitingRoomDisplay() != null ?
                    roomDto.getWaitingRoomDisplay() : null);
            room.setRoomCategoryLookupListId(roomDto.getRoomCategoryLookupListId() != null ?
                    roomDto.getRoomCategoryLookupListId() : null);
            room.setFloorName(roomDto.getFloorName() != null ?
                    roomDto.getFloorName() : null);
            room.setOtInd(roomDto.getOtInd() != null ?
                    roomDto.getOtInd() : null);
            room.setOpdInd(roomDto.getOtInd() != null ?
                    roomDto.getOpdInd() : null);
            room.setStatus(roomDto.getStatus() != null ?
                    roomDto.getStatus() : null);

            System.out.println(room);

            roomRepository.save(room);

        });

    }


    private LookupList validateRoom(RoomDto roomDto) {
        Long lookupListId = roomDto.getFloorLookupListId();
        return lookupListRepository.findById(lookupListId)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Floor LookupList not found with id [%s]", lookupListId)));

    }

    private Department validateDepartment(RoomDto roomDto) {
        Long departmentId = roomDto.getDepartmentId();
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Department not found with id [%s]", departmentId)));
    }


    public void changeRoomStatus(Long id) {

        Optional<Room> roomOptional = roomRepository.findById(id);
        if (!roomOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Room not found with id [%s]", id));
        }

        roomOptional.ifPresent(room -> {
            room.setStatus(0);
            roomRepository.save(room);
        });
    }

    public List<RoomDto> getAllRoomsByServiceUnitId(Long departmentId) {
        Department department = validateDepartment(departmentId);
        return roomRepository.findAllByDepartmentAndStatus(department, 1).stream()
                .map(room -> new ModelMapper().map(room, RoomDto.class))
                .collect(Collectors.toList());
    }

    public List<RoomDto> getAllActiveRooms() {
        return roomRepository.findAllByStatus(1).stream()
                .map(room -> new ModelMapper().map(room, RoomDto.class))
                .collect(Collectors.toList());
    }

    public Page<Room> getAllActiveRooms(String searchTerm, int page, int size) {

        final QRoom room = QRoom.room;
        BooleanBuilder whereCondition = new BooleanBuilder();

        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(room.department.departmentName.containsIgnoreCase(searchTerm));
            whereCondition.or(room.department.departmentUid.containsIgnoreCase(searchTerm));
            whereCondition.or(room.roomUid.containsIgnoreCase(searchTerm));
            whereCondition.or(room.roomName.containsIgnoreCase(searchTerm));
            whereCondition.or(room.roomDescription.containsIgnoreCase(searchTerm));
        }

        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<Room> query = new JPAQuery<>(entityManager);
        query.from(room)
                .orderBy(room.department.departmentName.asc(), room.roomName.asc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        return new PageImpl<>(query.fetch(), pageable, query.fetchCount()) ;
    }

    private Department validateDepartment(Long departmentId) {
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Department not found with id [%s]", departmentId)));
    }
}
