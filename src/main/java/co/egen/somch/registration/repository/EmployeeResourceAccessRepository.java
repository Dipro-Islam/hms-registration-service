package co.egen.somch.registration.repository;

import co.egen.somch.common.enums.registration_service.LookupEnum;
import co.egen.somch.registration.entity.EmployeeDepartment;
import co.egen.somch.registration.entity.EmployeeResourceAccess;
import co.egen.somch.registration.entity.LookupDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface EmployeeResourceAccessRepository extends JpaRepository<EmployeeResourceAccess, String>, QuerydslPredicateExecutor<EmployeeResourceAccess> {
	
	List<EmployeeResourceAccess> findByEnabledTrue();
}
