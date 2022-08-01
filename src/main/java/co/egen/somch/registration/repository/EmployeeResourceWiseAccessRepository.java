package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.EmployeeResourceWiseAccess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface EmployeeResourceWiseAccessRepository extends JpaRepository<EmployeeResourceWiseAccess, String>,
		QuerydslPredicateExecutor<EmployeeResourceWiseAccess> {
	
	List<EmployeeResourceWiseAccess> findByEnabledTrue();
}
