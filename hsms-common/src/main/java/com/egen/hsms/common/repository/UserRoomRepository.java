package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.QUserRoom;
import com.egen.hsms.common.entity.Room;
import com.egen.hsms.common.entity.User;
import com.egen.hsms.common.entity.UserRoom;
import com.querydsl.core.types.dsl.StringPath;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRoomRepository extends JpaRepository<UserRoom, Long> ,
        QuerydslPredicateExecutor<UserRoom>, QuerydslBinderCustomizer<QUserRoom> {

    @Override
    default void customize(QuerydslBindings bindings, QUserRoom root) {
        bindings.bind(String.class).first((StringPath path, String value) -> path.containsIgnoreCase(value));
    }

    List<UserRoom> findAllByUserAndStatus(User user,Integer status);
    Optional<UserRoom> findFirstByUserAndRoom(User user, Room room);
    
    Optional<UserRoom> findByUserIdAndRoomId(Long userId,Long roomId);
	
    
}
