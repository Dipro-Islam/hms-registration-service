package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String>{

    //List<User> findAllByStatus(Integer status);
    

}
