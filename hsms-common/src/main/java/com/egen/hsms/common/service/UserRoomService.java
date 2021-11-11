package com.egen.hsms.common.service;

import com.egen.hsms.common.confiq.CustomModelMapper;
import com.egen.hsms.common.dto.DoctorRoomStatus;
import com.egen.hsms.common.dto.UserRoomDto;
import com.egen.hsms.common.entity.QUserRoom;
import com.egen.hsms.common.entity.Room;
import com.egen.hsms.common.entity.User;
import com.egen.hsms.common.entity.UserRoom;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.RoomRepository;
import com.egen.hsms.common.repository.UserRepository;
import com.egen.hsms.common.repository.UserRoomRepository;
import com.egen.hsms.common.utill.ListUtil;
import com.egen.hsms.security.model.CurrentUser;
import com.egen.hsms.security.model.CurrentUserProvider;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
public class UserRoomService {

    private final EntityManager entityManager;
    private final UserRoomRepository userRoomRepository;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;
    private final CurrentUserProvider currentUserProvider;

    @Autowired
    public UserRoomService(EntityManager entityManager,
                           UserRoomRepository userRoomRepository,
                           UserRepository userRepository,
                           RoomRepository roomRepository,
                           CurrentUserProvider currentUserProvider) {
        this.entityManager = entityManager;
        this.userRoomRepository = userRoomRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
        this.currentUserProvider = currentUserProvider;
    }


    public UserRoom create(UserRoomDto userRoomDto) {

        UserRoom userRoom = new CustomModelMapper().mapper().map(userRoomDto, UserRoom.class);
        User user = validateUser(userRoomDto.getUserId());
        Room room = validateRoom(userRoomDto.getRoomId());
        Optional<UserRoom> userRoomOpt = userRoomRepository.findFirstByUserAndRoom(user, room);
        if (userRoomOpt.isPresent()) {
        	userRoom = userRoomOpt.get();
        }
        userRoom.setUser(user);
        userRoom.setRoom(room);
        userRoom.setStatus(userRoomDto.getStatus());       
        userRoom = userRoomRepository.save(userRoom);
        log.info("Room {} has been permit to user {}", user.getUsername(), room.getRoomName());
        return userRoom;

    }

    public UserRoom update(Long id, UserRoomDto userRoomDto) {

        User user = validateUser(userRoomDto.getUserId());
        Room room = validateRoom(userRoomDto.getRoomId());
        UserRoom userRoom = validateUserRoom(id);
        if (!Objects.equals(userRoom.getUser().getId(), userRoomDto.getUserId())
                || !Objects.equals(userRoom.getRoom().getId(), userRoomDto.getRoomId())) {
            userRoom.setUser(user);
            userRoom.setRoom(room);
        }
        userRoom.setStatus(userRoomDto.getStatus());
        userRoom.setState(userRoomDto.getState());
        userRoom = userRoomRepository.save(userRoom);
        log.info("Room {} has been permit to user {}", user.getUsername(), room.getRoomName());
        return userRoom;

    }

    public UserRoom roomStateChange(Long roomId, Integer state) {
        CurrentUser currentUser = currentUserProvider.getCurrentUser();
        List<Room> roomList = roomRepository.findByRoomUidIn(currentUser.getRooms());
        List<Long> roomIdList = roomList.stream().map(r -> r.getId()).collect(Collectors.toList());

        if (!ListUtil.isInList(roomIdList, roomId)) {
            throw new RuntimeException("Doctor do not have access to this room id " + roomId);
        }

        Optional<User> userOp = userRepository.findByKeycloakUserId(currentUser.getUserId());
        if (userOp.isPresent()) {
            Optional<UserRoom> userRoomOp = userRoomRepository.findByUserIdAndRoomId(userOp.get().getId(), roomId);
            if (userRoomOp.isPresent()) {
                UserRoom userRoom = userRoomOp.get();
                if (DoctorRoomStatus.isValid(state)) {
                    userRoom.setState(state);
                    return userRoomRepository.save(userRoom);
                } else {
                    throw new RuntimeException("illegal value");
                }
            } else {
                throw new RuntimeException("no room found");
            }
        } else {
            throw new RuntimeException("current user data not found");
        }

    }

    public UserRoomDto getUserRoomById(Long id) {
        return userRoomRepository.findById(id)
                .map(userRoom -> new ModelMapper().map(userRoom, UserRoomDto.class))
                .orElseThrow(() -> new NotFoundException(String
                        .format("User room not found with id[%s]", id)));
    }

    public UserRoom delete(Long id) {

        UserRoom userRoom = validateUserRoom(id);
        userRoom.setStatus(0);
        return userRoomRepository.save(userRoom);

    }

    public Page<UserRoomDto> getAllUserRoom(String searchTerm, int page, int size) {

        final QUserRoom userRoom = QUserRoom.userRoom;
        BooleanBuilder whereCondition = new BooleanBuilder();

        final JPAQuery<UserRoom> query = new JPAQuery<>(entityManager);
        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(userRoom.user.username.containsIgnoreCase(searchTerm));
            whereCondition.or(userRoom.user.email.containsIgnoreCase(searchTerm));
            whereCondition.or(userRoom.room.department.departmentName.containsIgnoreCase(searchTerm));
            whereCondition.or(userRoom.room.roomUid.containsIgnoreCase(searchTerm));
            whereCondition.or(userRoom.room.roomName.containsIgnoreCase(searchTerm));
        }

        Pageable pageable = PageRequest.of(page, size);
        query.from(userRoom)
                .orderBy(userRoom.id.asc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        List<UserRoomDto> userRoomList = query.fetch().stream()
                .map(itm -> new ModelMapper().map(itm, UserRoomDto.class))
                .collect(Collectors.toList());

        return new PageImpl<>(userRoomList, pageable, query.fetchCount());
    }

    public List<UserRoomDto> getUserRoomByUserId(Long userId) {
        return userRoomRepository.findAllByUserAndStatus(validateUser(userId),1).stream()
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


    public UserRoom getUserRoomByRoomId(Long roomId) {
        CurrentUser currentUser = currentUserProvider.getCurrentUser();
        List<Room> roomList = roomRepository.findByRoomUidIn(currentUser.getRooms());
        List<Long> roomIdList = roomList.stream().map(r -> r.getId()).collect(Collectors.toList());
        if (!ListUtil.isInList(roomIdList, roomId)) {
            throw new RuntimeException("Doctor do not have access to this room id " + roomId);
        }
        Optional<User> userOp = userRepository.findByKeycloakUserId(currentUser.getUserId());
        if (userOp.isPresent()) {
            return userRoomRepository.findByUserIdAndRoomId(userOp.get().getId(), roomId)
                    .orElseThrow(() -> new NotFoundException(String.format("User room not found with id [%s]", roomId)));
        } else {
            throw new RuntimeException("current user data not found");
        }
    }


}
