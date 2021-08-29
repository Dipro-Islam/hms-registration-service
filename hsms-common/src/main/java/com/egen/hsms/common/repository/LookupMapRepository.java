package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.LookupMap;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LookupMapRepository extends JpaRepository<LookupMap, Long> {
}
