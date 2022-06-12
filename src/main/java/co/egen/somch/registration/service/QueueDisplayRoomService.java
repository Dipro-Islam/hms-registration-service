package co.egen.somch.registration.service;

import co.egen.somch.registration.controller.response_dto.QueueDisplayRoomDepartmentResponse;
import co.egen.somch.registration.dto.QueueDisplayRoomDto;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.QueueDisplayRoomRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class QueueDisplayRoomService {
  private final EntityManager entityManager;
  private final QueueDisplayRoomRepository queueDisplayRoomRepository;
  private final EntityValidationService entityValidationService;
  private final ModelMapper modelMapper;

  public List<QueueDisplayRoomDepartmentResponse> saveQueueDisplayRoom(QueueDisplayRoomDto queueDisplayRoomDto) {
    queueDisplayRoomRepository.save()



    final QLookupDetail qLookupDetail = QLookupDetail.lookupDetail;
    final QQueueDisplayRoom qQueueDisplayRoom = QQueueDisplayRoom.queueDisplayRoom;
    final QRoom qRoom = QRoom.room;
    final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
    final QDepartment qDepartment = QDepartment.department;
    final JPAQuery<QueueDisplayRoomDepartmentResponse> query = new JPAQuery<>(entityManager);

    var list = query.from(qQueueDisplayRoom)
        .leftJoin(qQueueDisplayRoom.lookupDetail, qLookupDetail).fetchJoin()
        .leftJoin(qQueueDisplayRoom.room, qRoom).fetchJoin()
        .leftJoin(qDepartmentRoom.room, qRoom).fetchJoin()
        .leftJoin(qDepartmentRoom.department, qDepartment).fetchJoin()
        .where(qLookupDetail.id.eq(queueDisplayRoomDto.getLookupDetailId())
            .and(qRoom.enabled.eq(true)))
        .fetch();

  }

  public List<QueueDisplayRoomDto> getDisplayRoomWithDepartment() {
    final QLookupDetail qLookupDetail = QLookupDetail.lookupDetail;
    final QQueueDisplayRoom qQueueDisplayRoom = QQueueDisplayRoom.queueDisplayRoom;
    final QRoom qRoom = QRoom.room;
    final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
    final JPAQuery<Department> query = new JPAQuery<>(entityManager);


    //ld1, tv1, r1, room101, d1 , dept1
    //ld1, tv1, r2, room102, d1 , dept1
    //ld1, tv1, r3, room103, d1 , dept1

    //todo make a projection by QQueueDisplayRoom
    var departmentList = query.from(qQueueDisplayRoom)
        .leftJoin(qQueueDisplayRoom.room, qRoom)

        .fetch();

    return null;
  }
}
