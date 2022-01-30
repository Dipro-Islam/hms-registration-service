package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.dto.EmployeeRoomDto;
import co.egen.somch.registration.dto.projection.EmployeeRoomProjection;
import co.egen.somch.registration.dto.projection.QEmployeeRoomProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.EmployeeRepository;
import co.egen.somch.registration.repository.EmployeeRoomRepository;
import co.egen.somch.registration.repository.RoomRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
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
@RequiredArgsConstructor
public class EmployeeRoomService {

  private final EntityManager entityManager;
  private final EmployeeRoomRepository employeeRoomRepository;
  private final EmployeeRepository employeeRepository;
  private final RoomRepository roomRepository;

  public EmployeeRoom save(EmployeeRoomDto employeeRoomDto) {
    EmployeeRoom employeeRoom = getDtoToEntity(employeeRoomDto);
    return employeeRoomRepository.save(employeeRoom);
  }


  public EmployeeRoom update(String id, EmployeeRoomDto employeeRoomDto) {
    Optional<EmployeeRoom> employeeRoomOptional = employeeRoomRepository.findById(id);
    if (employeeRoomOptional.isEmpty()) {
      throw new NotFoundException(String.format("EmployeeRoom not found with id [%s]", id));
    }
    var ref = new Object() {
      EmployeeRoom updatedEmployeeRoom;
    };
    Employee employee = validateEmployee(employeeRoomDto.getEmployee().getId());
    Room room = validateRoom(employeeRoomDto.getRoom().getId());
    employeeRoomOptional.ifPresent(employeeRoom -> {
      employeeRoom.setEmployee(employee);
      employeeRoom.setRoom(room);
      ref.updatedEmployeeRoom = employeeRoomRepository.save(employeeRoom);
    });
    return ref.updatedEmployeeRoom;
  }

  public void disableEmployeeRoom(String id) {
    Optional<EmployeeRoom> employeeRoomOptional = employeeRoomRepository.findById(id);
    if (employeeRoomOptional.isEmpty()) {
      throw new NotFoundException(String.format("Employee Room not found with id [%s]", id));
    }
    employeeRoomOptional.ifPresent(employeeRoom -> {
      employeeRoom.setEnabled(false);
      employeeRoomRepository.save(employeeRoom);
    });
  }

  public EmployeeRoomProjection getEmployeeRoomById(String id) {
    final QEmployeeRoom er = QEmployeeRoom.employeeRoom;
    final QRoom r = QRoom.room;
    final QEmployee e = QEmployee.employee;
    final JPAQuery<EmployeeRoom> query = new JPAQuery<>(entityManager);

    return query.from(er)
        .leftJoin(er.employee, e)
        .leftJoin(er.room, r)
        .where(er.enabled.eq(true).and(er.id.eq(id)))
        .select(new QEmployeeRoomProjection(er.id, e.id, e.username, e.email, e.designation,
            e.fullName, e.firstName, e.lastName, e.fatherName, e.motherName, r.id,
            r.name, r.description, r.capacity, r.size, r.floorName))
        .fetchFirst();
  }

  public Page<EmployeeRoomProjection> getAllEmployeeRoomPage(String searchTerm, int page, int size) {
    final QEmployeeRoom er = QEmployeeRoom.employeeRoom;
    final QRoom r = QRoom.room;
    final QEmployee e = QEmployee.employee;

    BooleanBuilder whereCondition = new BooleanBuilder();
    final JPAQuery<EmployeeRoom> query = new JPAQuery<>(entityManager);
    if (!StringUtils.isEmpty(searchTerm)) {
      whereCondition.or(er.employeeId.containsIgnoreCase(searchTerm));
      whereCondition.or(er.roomId.containsIgnoreCase(searchTerm));
    }
    Pageable pageable = PageRequest.of(page, size);
    query.from(er)
        .leftJoin(er.employee, e)
        .leftJoin(er.room, r)
        .where(whereCondition.and(er.enabled.eq(true)))
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset());

    List<EmployeeRoomProjection> employeeRoomProjectionList = query
        .select(new QEmployeeRoomProjection(er.id, e.id, e.username, e.email, e.designation,
            e.fullName, e.firstName, e.lastName, e.fatherName, e.motherName, r.id,
            r.name, r.description, r.capacity, r.size, r.floorName))
        .fetch();
    return new PageImpl<>(employeeRoomProjectionList, pageable, query.fetchCount());
  }

  public List<EmployeeRoomProjection> getAllEmployeeRoomList() {
    final QEmployeeRoom er = QEmployeeRoom.employeeRoom;
    final QRoom r = QRoom.room;
    final QEmployee e = QEmployee.employee;
    final JPAQuery<EmployeeRoom> query = new JPAQuery<>(entityManager);

    return query.from(er)
        .leftJoin(er.employee, e)
        .leftJoin(er.room, r)
        .where(er.enabled.eq(true))
        .select(new QEmployeeRoomProjection(er.id, e.id, e.username, e.email, e.designation,
            e.fullName, e.firstName, e.lastName, e.fatherName, e.motherName, r.id,
            r.name, r.description, r.capacity, r.size, r.floorName))
        .fetch();
  }

  private Employee validateEmployee(String employeeId) {
    return employeeRepository.findById(employeeId)
        .orElseThrow(() -> new NotFoundException(
            String.format("Employee not found with id [%s]", employeeId)));
  }

  private Room validateRoom(String roomId) {
    return roomRepository.findById(roomId)
        .orElseThrow(() -> new NotFoundException(
            String.format("Room not found with id [%s]", roomId)));
  }

  private EmployeeRoom validateEmployeeRoom(String id) {
    return employeeRoomRepository.findById(id)
        .orElseThrow(() -> new NotFoundException(
            String.format("Employee room not found with id [%s]", id)));
  }

  public EmployeeRoom getDtoToEntity(EmployeeRoomDto employeeRoomDto){
    return new EmployeeRoom()
        .setId(employeeRoomDto.getId())
        .setRoom(new Room(employeeRoomDto.getRoom().getId()))
        .setEmployee(new Employee(employeeRoomDto.getEmployee().getId()));
  }

}
