package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.AppointmentQueueDisplayRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface AppointmentQueueDisplayRoomRepository extends JpaRepository<AppointmentQueueDisplayRoom, String>,
        QuerydslPredicateExecutor<AppointmentQueueDisplayRoom> {


}
