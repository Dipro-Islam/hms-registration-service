package com.egen.hsms.common.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.egen.hsms.common.entity.Lookup;


/**
 * Spring Data JPA repository for the {@link Lookup} entity.
 */
@Repository
public interface LookupRepository extends JpaRepository<Lookup, Long>{

   
}
