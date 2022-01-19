package co.egen.somch.registration.service;

import co.egen.somch.common.confiq.CustomModelMapper;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.security.model.CurrentUser;
import co.egen.somch.common.security.model.CurrentUserProvider;
import co.egen.somch.registration.dto.EmployeeRoomDto;
import co.egen.somch.registration.entity.QEmployeeRoom;
import co.egen.somch.registration.entity.Room;
import co.egen.somch.registration.entity.User;
import co.egen.somch.registration.entity.EmployeeRoom;
import co.egen.somch.registration.repository.RoomRepository;
import co.egen.somch.registration.repository.UserRepository;
import co.egen.somch.registration.repository.EmployeeRoomRepository;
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
import javax.transaction.Transactional;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class EmployeeRoomService {

    private final EntityManager entityManager;
    private final EmployeeRoomRepository employeeRoomRepository;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;
    private final CurrentUserProvider currentUserProvider;

    @Autowired
    public EmployeeRoomService(EntityManager entityManager,
                               EmployeeRoomRepository employeeRoomRepository,
                               UserRepository userRepository,
                               RoomRepository roomRepository,
                               CurrentUserProvider currentUserProvider) {
        this.entityManager = entityManager;
        this.employeeRoomRepository = employeeRoomRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
        this.currentUserProvider = currentUserProvider;
    }

    public EmployeeRoom create(EmployeeRoomDto employeeRoomDto) {
        /*EmployeeRoom employeeRoom = new CustomModelMapper().mapper().map(employeeRoomDto, EmployeeRoom.class);
        User user = validateUser(employeeRoomDto.getUserId());
        Room room = validateRoom(employeeRoomDto.getRoomId());
        Optional<EmployeeRoom> userRoomOpt = employeeRoomRepository.findFirstByEmployeeAndRoom(user, room);
        if (userRoomOpt.isPresent()) {
        	employeeRoom = userRoomOpt.get();
        }
        employeeRoom.setRoom(room);
        employeeRoom.setStatus(employeeRoomDto.getStatus());
        employeeRoom = employeeRoomRepository.save(employeeRoom);
        return employeeRoom;*/
        return null;
    }

    public EmployeeRoom update(String id, EmployeeRoomDto employeeRoomDto) {
        /*User user = validateUser(employeeRoomDto.getUserId());
        Room room = validateRoom(employeeRoomDto.getRoomId());
        EmployeeRoom employeeRoom = validateUserRoom(id);
        if (!Objects.equals(employeeRoom.getEmployee().getId(), employeeRoomDto.getUserId())
                || !Objects.equals(employeeRoom.getRoom().getId(), employeeRoomDto.getRoomId())) {
            employeeRoom.setRoom(room);
        }
        employeeRoom.setStatus(employeeRoomDto.getStatus());
        employeeRoom.setState(employeeRoomDto.getState());
        employeeRoom = employeeRoomRepository.save(employeeRoom);
        return employeeRoom;*/
        return null;
    }

    public EmployeeRoom roomStateChange(String roomId, Integer state) {
        /*CurrentUser currentUser = currentUserProvider.getCurrentUser();
        List<Room> roomList = roomRepository.findByRoomUidIn(currentUser.getRooms());
        List<Long> roomIdList = roomList.stream().map(r -> r.getId()).collect(Collectors.toList());
        if (!ListUtil.isInList(roomIdList, roomId)) {
            throw new RuntimeException("Doctor do not have access to this room id " + roomId);
        }
        Optional<User> userOp = userRepository.findByKeycloakUserId(currentUser.getUserId());
        if (userOp.isPresent()) {
            Optional<EmployeeRoom> userRoomOp = employeeRoomRepository.findByEmployeeIdAndRoomId(userOp.get().getId(), roomId);
            if (userRoomOp.isPresent()) {
                EmployeeRoom employeeRoom = userRoomOp.get();
                if (DoctorRoomStatusEnum.isValid(state)) {
                    employeeRoom.setState(state);
                    return employeeRoomRepository.save(employeeRoom);
                } else {
                    throw new RuntimeException("illegal value");
                }
            } else {
                throw new RuntimeException("no room found");
            }
        } else {
            throw new RuntimeException("current user data not found");
        }*/
        return null;
    }

    public EmployeeRoomDto getUserRoomById(String id) {
        return employeeRoomRepository.findById(id)
                .map(employeeRoom -> new ModelMapper().map(employeeRoom, EmployeeRoomDto.class))
                .orElseThrow(() -> new NotFoundException(String.format("User room not found with id[%s]", id)));
    }

    public EmployeeRoom delete(String id) {
        EmployeeRoom employeeRoom = validateUserRoom(id);
        employeeRoom.setStatus(0);
        return employeeRoomRepository.save(employeeRoom);
    }

    public Page<EmployeeRoomDto> getAllUserRoom(String searchTerm, int page, int size) {
        final QEmployeeRoom qEmployeeRoom = QEmployeeRoom.employeeRoom;
        BooleanBuilder whereCondition = new BooleanBuilder();
        final JPAQuery<EmployeeRoom> query = new JPAQuery<>(entityManager);
        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(qEmployeeRoom.employee.username.containsIgnoreCase(searchTerm));
            whereCondition.or(qEmployeeRoom.employee.email.containsIgnoreCase(searchTerm));
            whereCondition.or(qEmployeeRoom.room.department.name.containsIgnoreCase(searchTerm));
            whereCondition.or(qEmployeeRoom.room.roomUid.containsIgnoreCase(searchTerm));
            whereCondition.or(qEmployeeRoom.room.roomName.containsIgnoreCase(searchTerm));
        }
        Pageable pageable = PageRequest.of(page, size);
        query.from(qEmployeeRoom)
                .orderBy(qEmployeeRoom.id.asc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());
        List<EmployeeRoomDto> userRoomList = query.fetch().stream()
                .map(itm -> new ModelMapper().map(itm, EmployeeRoomDto.class))
                .collect(Collectors.toList());
        return new PageImpl<>(userRoomList, pageable, query.fetchCount());
    }

    public List<EmployeeRoomDto> getUserRoomByUserId(String userId) {
        /*return employeeRoomRepository.findAllByEmployeeAndStatus(validateUser(userId), 1).stream()
                .map(employeeRoom -> new ModelMapper().map(employeeRoom, EmployeeRoomDto.class))
                .collect(Collectors.toList());*/
        return null;
    }

    private User validateUser(String userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(String.format("User not found with id [%s]", userId)));
    }

    private Room validateRoom(String roomId) {
        return roomRepository.findById(roomId)
                .orElseThrow(() -> new NotFoundException(String.format("Room not found with id [%s]", roomId)));
    }

    private EmployeeRoom validateUserRoom(String id) {
        return employeeRoomRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("User room not found with id [%s]", id)));
    }

    public EmployeeRoom getUserRoomByRoomId(String roomId) {
        CurrentUser currentUser = currentUserProvider.getCurrentUser();
        /*List<Room> roomList = roomRepository.findByRoomUidIn(currentUser.getRooms());
        List<Long> roomIdList = roomList.stream().map(r -> r.getId()).collect(Collectors.toList());
        if (!ListUtil.isInList(roomIdList, roomId)) {
            throw new RuntimeException("Doctor do not have access to this room id " + roomId);
        }
        Optional<User> userOp = userRepository.findByKeycloakUserId(currentUser.getUserId());
        if (userOp.isPresent()) {
            return employeeRoomRepository.findByEmployeeIdAndRoomId(userOp.get().getId(), roomId)
                    .orElseThrow(() -> new NotFoundException(String.format("User room not found with id [%s]", roomId)));
        } else {
            throw new RuntimeException("current user data not found");
        }*/
        return null;
    }
    
}
