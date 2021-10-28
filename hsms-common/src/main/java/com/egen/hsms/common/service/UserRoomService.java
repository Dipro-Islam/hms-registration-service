package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.UserRoomDto;
import com.egen.hsms.common.dto.UserRoomRest;
import com.egen.hsms.common.entity.QUserRoom;
import com.egen.hsms.common.entity.Room;
import com.egen.hsms.common.entity.User;
import com.egen.hsms.common.entity.UserRoom;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.RoomRepository;
import com.egen.hsms.common.repository.UserRepository;
import com.egen.hsms.common.repository.UserRoomRepository;
import com.egen.hsms.utill.common.DateUtility;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import org.apache.commons.lang.StringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class UserRoomService {

    private final EntityManager entityManager;
    private final UserRoomRepository userRoomRepository;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;

    @Autowired
    public UserRoomService(EntityManager entityManager,
                           UserRoomRepository userRoomRepository,
                           UserRepository userRepository,
                           RoomRepository roomRepository) {
        this.entityManager = entityManager;
        this.userRoomRepository = userRoomRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
    }

    public void create(UserRoomDto userRoomDto) {

        UserRoom userRoom = new ModelMapper().map(userRoomDto, UserRoom.class);
        User user = validateUser(userRoomDto.getUserId());
        Room room = validateRoom(userRoomDto.getRoomId());

        if (userRoomRepository.findByUserAndRoom(user, room).isPresent()) {
            throw new IllegalArgumentException(String
                    .format("User room exists by user [%s] and room [%s]", user.getId(), room.getId()));
        }

        userRoom.setUser(user);
        userRoom.setRoom(room);
        userRoom.setStatus(userRoomDto.getStatus());
        userRoomRepository.save(userRoom);
    }

    public void update(Long id, UserRoomDto userRoomDto) {

        User user = validateUser(userRoomDto.getUserId());
        Room room = validateRoom(userRoomDto.getRoomId());
        UserRoom userRoom = validateUserRoom(id);
        if (!Objects.equals(userRoom.getUser().getId(), userRoomDto.getUserId())
                || !Objects.equals(userRoom.getRoom().getId(), userRoomDto.getRoomId())) {
            Optional<UserRoom> userRoomOpt = userRoomRepository.findByUserAndRoom(user, room);
            if (userRoomOpt.isPresent()) {
                throw new IllegalArgumentException(String
                        .format("User room exists by user [%s] and room [%s]", user.getId(), room.getId()));
            }
            userRoom.setUser(user);
            userRoom.setRoom(room);
        }
        userRoom.setStatus(userRoomDto.getStatus());
        userRoomRepository.save(userRoom);

    }

    public UserRoomRest getUserRoomById(Long id) {
        return userRoomRepository.findById(id)
                .map(userRoom -> new ModelMapper().map(userRoom, UserRoomRest.class))
                .orElseThrow(() -> new NotFoundException(String
                        .format("User room not found with id[%s]", id)));
    }

    public void delete(Long id) {

        UserRoom userRoom = validateUserRoom(id);
        userRoom.setStatus(0);
        userRoomRepository.save(userRoom);

    }

    public Page<UserRoomRest> getAllUserRoom(int page, int size) {

        final QUserRoom userRoom = QUserRoom.userRoom;
        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<UserRoom> query = new JPAQuery<>(entityManager);
        query.from(userRoom)
                .orderBy(userRoom.id.asc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        List<UserRoomRest> userRoomList = query.fetch().stream()
                .map(itm -> new ModelMapper().map(itm, UserRoomRest.class))
                .collect(Collectors.toList());

        return new PageImpl<>(userRoomList, pageable, query.fetchCount());
    }

    public List<UserRoomDto> getUserRoomByUserId(Long userId) {
        return userRoomRepository.findAllByUser(validateUser(userId)).stream()
                .map(userRoom -> new ModelMapper().map(userRoom, UserRoomDto.class))
                .collect(Collectors.toList());
    }

    private User validateUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(String
                        .format("User not found with id [%s]", userId)));
    }

    private Room validateRoom(Long roomId) {
        return roomRepository.findById(roomId)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Room not found with id [%s]", roomId)));
    }

    private UserRoom validateUserRoom(Long id) {
        return userRoomRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("User room not found with id [%s]", id)));
    }


}
