package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.GrantServiceUnit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrantServiceUnitRepository extends JpaRepository<GrantServiceUnit, Long> {

}
