package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.LookupDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LookupDetailRepository extends JpaRepository<LookupDetail, String>,
	QuerydslPredicateExecutor<LookupDetail> {
	
	List<LookupDetail> findByEnabledTrue();
	
	List<LookupDetail> findByLookupDetailEnumKeyIn(List<String> lookupDetailEnumKey);
}
