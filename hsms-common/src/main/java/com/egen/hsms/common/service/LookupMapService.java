package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.LookupMapDto;
import com.egen.hsms.common.dto.RoomDto;
import com.egen.hsms.common.entity.LookupMap;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.LookupMapRepository;
import com.egen.hsms.common.repository.LookupRepository;
import com.egen.hsms.common.repository.RoomRepository;
import com.egen.hsms.common.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LookupMapService {

    private final LookupMapRepository lookupMapRepository;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;
    private final LookupRepository lookupRepository;

    @Autowired
    public LookupMapService(LookupMapRepository lookupMapRepository,
                            UserRepository userRepository,
                            RoomRepository roomRepository,
                            LookupRepository lookupRepository) {
        this.lookupMapRepository = lookupMapRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
        this.lookupRepository = lookupRepository;
    }


    public void createLookupMap(LookupMapDto lookupMapDto) {

        LookupMap lookupMap = new ModelMapper().map(lookupMapDto, LookupMap.class);

        validate(lookupMapDto);

        lookupMapRepository.save(lookupMap);

    }

    private void validate(LookupMapDto lookupMapDto) {
        if(lookupMapDto.getUserId()!=null) {
            Long userId = lookupMapDto.getUserId();
            userRepository.findById(userId)
                    .orElseThrow(()-> new NotFoundException(String
                            .format("User not found with id [%s]", userId)));
        }


        if(lookupMapDto.getRoomId()!=null) {
            Long roomId = lookupMapDto.getRoomId();
            roomRepository.findById(roomId)
                    .orElseThrow(()-> new NotFoundException(String
                            .format("Room not found with id [%s]", roomId)));
        }


        if(lookupMapDto.getLookupId()!=null) {
            Long lookupId = lookupMapDto.getLookupId();
            lookupRepository.findById(lookupId)
                    .orElseThrow(()-> new NotFoundException(String
                            .format("Lookup not found with id [%s]", lookupId)));
        }
    }

    public LookupMapDto getLookupMapById(Long id) {

        return lookupMapRepository.findById(id)
                .map(lookupMap -> new ModelMapper().map(lookupMap, LookupMapDto.class))
                .orElseThrow(()-> new NotFoundException(String
                        .format("Lookup Map not found with id [%s]", id)));
    }
}
