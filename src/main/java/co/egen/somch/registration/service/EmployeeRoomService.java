package co.egen.somch.registration.service;

import co.egen.somch.common.dto.CurrentEmployeeDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.registration.dto.EmployeeRoomDto;
import co.egen.somch.registration.entity.EmployeeRoom;
import co.egen.somch.registration.entity.Patient;
import co.egen.somch.registration.entity.QEmployeeRoom;
import co.egen.somch.registration.entity.Room;
import co.egen.somch.registration.repository.EmployeeRoomRepository;
import co.egen.somch.registration.repository.PatientRepository;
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
import java.util.stream.Collectors;

@Service
@Slf4j
public class EmployeeRoomService {

    private final EntityManager entityManager;
    private final EmployeeRoomRepository employeeRoomRepository;
    private final PatientRepository patientRepository;
    private final RoomRepository roomRepository;
    private final CurrentEmployeeProvider currentEmployeeProvider;

    @Autowired
    public EmployeeRoomService(EntityManager entityManager,
                               EmployeeRoomRepository employeeRoomRepository,
                               PatientRepository patientRepository,
                               RoomRepository roomRepository,
                               CurrentEmployeeProvider currentEmployeeProvider) {
        this.entityManager = entityManager;
        this.employeeRoomRepository = employeeRoomRepository;
        this.patientRepository = patientRepository;
        this.roomRepository = roomRepository;
        this.currentEmployeeProvider = currentEmployeeProvider;
    }

    public EmployeeRoom create(EmployeeRoomDto employeeRoomDto) {
        EmployeeRoom employeeRoom = new ModelMapper().map(employeeRoomDto, EmployeeRoom.class);
        return employeeRoomRepository.save(employeeRoom);
    }

    public EmployeeRoom update(String id, EmployeeRoomDto employeeRoomDto) {
        /*Patient user = validateUser(employeeRoomDto.getUserId());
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
        /*CurrentUser currentUser = currentEmployeeProvider.getCurrentUser();
        List<Room> roomList = roomRepository.findByRoomUidIn(currentUser.getRooms());
        List<Long> roomIdList = roomList.stream().map(r -> r.getId()).collect(Collectors.toList());
        if (!ListUtil.isInList(roomIdList, roomId)) {
            throw new RuntimeException("Doctor do not have access to this room id " + roomId);
        }
        Optional<Patient> userOp = userRepository.findByKeycloakUserId(currentUser.getUserId());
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
                .orElseThrow(() -> new NotFoundException(String.format("Patient room not found with id[%s]", id)));
    }

    public EmployeeRoom delete(String id) {
        EmployeeRoom employeeRoom = validateUserRoom(id);
        employeeRoom.setEnabled(false);
        return employeeRoomRepository.save(employeeRoom);
    }

    public Page<EmployeeRoomDto> getAllUserRoom(String searchTerm, int page, int size) {
        final QEmployeeRoom qEmployeeRoom = QEmployeeRoom.employeeRoom;
        BooleanBuilder whereCondition = new BooleanBuilder();
        final JPAQuery<EmployeeRoom> query = new JPAQuery<>(entityManager);
        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(qEmployeeRoom.employee.username.containsIgnoreCase(searchTerm));
            whereCondition.or(qEmployeeRoom.employee.email.containsIgnoreCase(searchTerm));
            whereCondition.or(qEmployeeRoom.room.id.containsIgnoreCase(searchTerm));
            whereCondition.or(qEmployeeRoom.room.name.containsIgnoreCase(searchTerm));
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

    private Patient validateUser(String userId) {
        return patientRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(String.format("Patient not found with id [%s]", userId)));
    }

    private Room validateRoom(String roomId) {
        return roomRepository.findById(roomId)
                .orElseThrow(() -> new NotFoundException(String.format("Room not found with id [%s]", roomId)));
    }

    private EmployeeRoom validateUserRoom(String id) {
        return employeeRoomRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Patient room not found with id [%s]", id)));
    }

    public EmployeeRoom getUserRoomByRoomId(String roomId) {
        CurrentEmployeeDto currentEmployee = currentEmployeeProvider.getCurrentEmployee();
        /*List<Room> roomList = roomRepository.findByRoomUidIn(currentUser.getRooms());
        List<Long> roomIdList = roomList.stream().map(r -> r.getId()).collect(Collectors.toList());
        if (!ListUtil.isInList(roomIdList, roomId)) {
            throw new RuntimeException("Doctor do not have access to this room id " + roomId);
        }
        Optional<Patient> userOp = userRepository.findByKeycloakUserId(currentUser.getUserId());
        if (userOp.isPresent()) {
            return employeeRoomRepository.findByEmployeeIdAndRoomId(userOp.get().getId(), roomId)
                    .orElseThrow(() -> new NotFoundException(String.format("Patient room not found with id [%s]", roomId)));
        } else {
            throw new RuntimeException("current user data not found");
        }*/
        return null;
    }
    
}
