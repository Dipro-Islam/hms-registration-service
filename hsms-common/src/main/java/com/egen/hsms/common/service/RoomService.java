package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.RoomDto;
import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.entity.Room;
import com.egen.hsms.common.entity.RoomView;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.LookupListRepository;
import com.egen.hsms.common.repository.RoomRepository;
import com.egen.hsms.common.repository.RoomViewRepository;
import com.egen.hsms.common.repository.DepartmentRepository;
import com.egen.hsms.utill.common.RandomStringGenerator;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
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
        this.entityManager =entityManager;
        this.roomRepository = roomRepository;
        this.lookupListRepository = lookupListRepository;
        this.departmentRepository = departmentRepository;
        this.roomViewRepository = roomViewRepository;
    }


    public void createNewRoom(RoomDto roomDto) {
        Room room = new ModelMapper().map(roomDto, Room.class);

        validate(roomDto);

        room = roomRepository.save(room);
        room.setRoomUid(RandomStringGenerator.uid(room.getId()));
        roomRepository.save(room);
    }

    public RoomDto getRoomById(Long id) {

        Optional<Room> roomOptional = roomRepository.findById(id);
        if (!roomOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Room not found with id [%s]", id));
        }
        return roomOptional.map(room -> new ModelMapper().map(room, RoomDto.class))
                .orElse(new RoomDto());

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

        validate(roomDto);

        roomOptional.ifPresent(room -> {
            room.setRoomName(room.getRoomName() != null ?
                    roomDto.getRoomName() : null);
            room.setRoomDescription(room.getRoomDescription() != null ?
                    roomDto.getRoomDescription() : null);
            room.setFloorLookupListId(room.getFloorLookupListId() != null ?
                    roomDto.getFloorLookupListId() : null);
            room.setRoomCapacity(room.getRoomCapacity() != null ?
                    roomDto.getRoomCapacity() : null);
            room.setSize(room.getSize() != null ?
                    roomDto.getSize() : null);
//            room.setDepartmentId(room.getDepartmentId() != null ?
//                    roomDto.getDepartmentId() : null);
            room.setWaitingRoomDisplay(room.getWaitingRoomDisplay() != null ?
                    roomDto.getWaitingRoomDisplay() : null);
            room.setRoomCategoryLookupListId(room.getRoomCategoryLookupListId() != null ?
                    roomDto.getRoomCategoryLookupListId() : null);
            room.setFloorName(room.getFloorName() != null ?
                    roomDto.getFloorName() : null);
            room.setOtInd(room.getOtInd() != null ?
                    roomDto.getOtInd() : null);
            room.setOpdInd(room.getOtInd() != null ?
                    roomDto.getOpdInd() : null);
            room.setStatus(room.getStatus() != null ?
                    roomDto.getStatus() : null);

            roomRepository.save(room);

        });

    }


    private void validate(RoomDto roomDto) {
        if (Objects.nonNull(roomDto.getFloorLookupListId())) {
            Long lookupListId = roomDto.getFloorLookupListId();
            lookupListRepository.findById(lookupListId)
                    .orElseThrow(() -> new NotFoundException(String
                            .format("Floor LookupList not found with id [%s]", lookupListId)));
        }

        if (Objects.nonNull(roomDto.getDepartmentId())) {
            Long departmentId = roomDto.getDepartmentId();
            departmentRepository.findById(departmentId)
                    .orElseThrow(() -> new NotFoundException(String
                            .format("Department not found with id [%s]", departmentId)));
        }

        if (Objects.nonNull(roomDto.getRoomCategoryLookupListId())) {
            Long lookupListId = roomDto.getRoomCategoryLookupListId();
            lookupListRepository.findById(lookupListId)
                    .orElseThrow(() -> new NotFoundException(String
                            .format("Room Category LookupList not found with id [%s]", lookupListId)));
        }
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
                .map(room-> new ModelMapper().map(room, RoomDto.class))
                .collect(Collectors.toList());
    }

    public Page<RoomView> getAllActiveRooms(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page,size, Sort.by("suName", "roomName"));
        return roomViewRepository.findAllByStatus(1, pageRequest);
    }

    private Department validateDepartment(Long departmentId) {
        return departmentRepository.findById(departmentId)
                .orElseThrow(()-> new NotFoundException(String
                        .format("Department not found with id [%s]", departmentId)));
    }
}
