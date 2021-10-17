package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.UserRoomDto;
import com.egen.hsms.common.entity.Room;
import com.egen.hsms.common.entity.User;
import com.egen.hsms.common.entity.UserRoom;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.RoomRepository;
import com.egen.hsms.common.repository.UserRepository;
import com.egen.hsms.common.repository.UserRoomRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserRoomService {

    private UserRoomRepository userRoomRepository;
    private UserRepository userRepository;
    private RoomRepository roomRepository;

    @Autowired
    public UserRoomService(UserRoomRepository userRoomRepository,
                           UserRepository userRepository,
                           RoomRepository roomRepository) {
        this.userRoomRepository = userRoomRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
    }

    public void create(UserRoomDto userRoomDto) {

        UserRoom userRoom = new ModelMapper().map(userRoomDto, UserRoom.class);
        userRoom.setUser(validateUser(userRoomDto.getUserId()));
        userRoom.setRoom(validateRoom(userRoomDto.getRoomId()));

        userRoomRepository.save(userRoom);
    }

    private User validateUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(()-> new NotFoundException(String
                        .format("User not found with id [%s]", userId)));
    }

    private Room validateRoom(Long roomId) {
        return roomRepository.findById(roomId)
                .orElseThrow(()-> new NotFoundException(String
                        .format("Room not found with id [%s]", roomId)));
    }

}
