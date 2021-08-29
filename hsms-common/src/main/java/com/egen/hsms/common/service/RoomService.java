package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.LookupDto;
import com.egen.hsms.common.dto.LookupListDto;
import com.egen.hsms.common.dto.RoomDto;
import com.egen.hsms.common.entity.Lookup;
import com.egen.hsms.common.entity.LookupList;
import com.egen.hsms.common.entity.Room;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.LookupListRepository;
import com.egen.hsms.common.repository.RoomRepository;
import com.egen.hsms.common.repository.ServiceUnitRepository;
import com.egen.hsms.utill.common.RandomStringGenerator;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class RoomService {

    private final RoomRepository roomRepository;
    private final LookupListRepository lookupListRepository;
    private final ServiceUnitRepository serviceUnitRepository;

    @Autowired
    public RoomService(RoomRepository roomRepository,
                       LookupListRepository lookupListRepository,
                       ServiceUnitRepository serviceUnitRepository) {
        this.roomRepository = roomRepository;
        this.lookupListRepository = lookupListRepository;
        this.serviceUnitRepository = serviceUnitRepository;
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


    private void validate(RoomDto roomDto) {
        if (roomDto.getFloorLookupListId() != null) {
            Long lookupListId = roomDto.getFloorLookupListId();
            lookupListRepository.findById(lookupListId)
                    .orElseThrow(() -> new NotFoundException(String
                            .format("Floor LookupList not found with id [%s]", lookupListId)));
        }

        if (roomDto.getServiceUnitId() != null) {
            Long serviceUnitId = roomDto.getServiceUnitId();
            serviceUnitRepository.findById(serviceUnitId)
                    .orElseThrow(() -> new NotFoundException(String
                            .format("Service unit not found with id [%s]", serviceUnitId)));
        }

        if (roomDto.getRoomCategoryLookupListId() != null) {
            Long lookupListId = roomDto.getRoomCategoryLookupListId();
            lookupListRepository.findById(lookupListId)
                    .orElseThrow(() -> new NotFoundException(String
                            .format("Room Category LookupList not found with id [%s]", lookupListId)));
        }
    }


}
