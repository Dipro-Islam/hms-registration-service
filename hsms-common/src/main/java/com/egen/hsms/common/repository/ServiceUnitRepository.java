package com.egen.hsms.common.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.egen.hsms.common.entity.ServiceUnit;

@Repository
public interface ServiceUnitRepository extends JpaRepository<ServiceUnit, Long> {

   
}
