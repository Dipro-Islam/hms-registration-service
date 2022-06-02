package co.egen.somch.registration.service;

import co.egen.somch.registration.dto.QueueDisplayRoomDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.QDepartmentRoom;
import co.egen.somch.registration.entity.QLookupDetail;
import co.egen.somch.registration.entity.QQueueDisplayRoom;
import co.egen.somch.registration.entity.QRoom;
import co.egen.somch.registration.repository.QueueDisplayRoomRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.DepartmentPredicateService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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


    public List<QueueDisplayRoomDto> getDisplayRoomWithDepartment(){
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
