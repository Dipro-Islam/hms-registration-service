package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

    @Query(value = "select p.* from mis_person p\n" +
            "where p.person_pk_no=:id", nativeQuery = true)
    Optional<Person> getPersonById(@Param("id") Long id);


//    @Query(value = "select p.* from mis_person p\n" +
//            "where p.person_pk_no=:uid", nativeQuery = true)
    Optional<Person> findByPersonUid(String uid);
}
