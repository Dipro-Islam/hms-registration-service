package co.egen.somch.registration.service;

import co.egen.somch.registration.dto.AppointmentQueueDisplayRoomDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.QDepartmentRoom;
import co.egen.somch.registration.entity.QLookupDetail;
import co.egen.somch.registration.entity.QAppointmentQueueDisplayRoom;
import co.egen.somch.registration.entity.QRoom;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.AppointmentQueueDisplayRoomRepository;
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
public class AppointmentQueueDisplayRoomService {
    private final EntityManager entityManager;
    private final AppointmentQueueDisplayRoomRepository appointmentQueueDisplayRoomRepository;
    private final EntityValidationService entityValidationService;
    private final ModelMapper modelMapper;

    public List<AppointmentQueueDisplayRoomDto> saveAppointmentQueueDisplayRoom(AppointmentQueueDisplayRoomDto appointmentQueueDisplayRoomDto) {
        List<AppointmentQueueDisplayRoom> appointmentQueueDisplayRoomList = new ArrayList<>();
        appointmentQueueDisplayRoomRepository.
    }

    public List<AppointmentQueueDisplayRoomDto> getDisplayRoomWithDepartment(){
        final QLookupDetail qLookupDetail = QLookupDetail.lookupDetail;
        final QAppointmentQueueDisplayRoom qAppointmentQueueDisplayRoom = QAppointmentQueueDisplayRoom.appointmentQueueDisplayRoom;
        final QRoom qRoom = QRoom.room;
        final QDepartmentRoom qDepartmentRoom = QDepartmentRoom.departmentRoom;
        final JPAQuery<Department> query = new JPAQuery<>(entityManager);


        //ld1, tv1, r1, room101, d1 , dept1
        //ld1, tv1, r2, room102, d1 , dept1
        //ld1, tv1, r3, room103, d1 , dept1

        //todo make a projection by QQueueDisplayRoom
        var departmentList = query.from(qAppointmentQueueDisplayRoom)
                .leftJoin(qAppointmentQueueDisplayRoom.room, qRoom)

                .fetch();

        return null;
    }


}
