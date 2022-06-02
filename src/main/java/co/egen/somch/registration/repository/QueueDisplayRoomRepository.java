package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.QueueDisplayRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface QueueDisplayRoomRepository extends JpaRepository<QueueDisplayRoom, String>,
        QuerydslPredicateExecutor<QueueDisplayRoom> {


}
