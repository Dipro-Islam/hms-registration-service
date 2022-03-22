package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.LookupDetail;
import co.egen.somch.registration.enums.LookupEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LookupDetailRepository extends JpaRepository<LookupDetail, String>,
	QuerydslPredicateExecutor<LookupDetail> {
	
	List<LookupDetail> findByEnabledTrue();
	
	List<LookupDetail> findByLookupEnumKeyIn(List<LookupEnum> lookupDetailEnumKey);
}
