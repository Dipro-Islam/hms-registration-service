package co.egen.somch.registration.repository;

import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.registration.entity.EmployeeResourceWiseAccess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface EmployeeResourceWiseAccessRepository extends JpaRepository<EmployeeResourceWiseAccess, String>,
		QuerydslPredicateExecutor<EmployeeResourceWiseAccess> {
	
	List<EmployeeResourceWiseAccess> findByEnabledTrue();

	List<EmployeeResourceWiseAccess> findAllByEmployeeIdAndResourceEnumKeyAndResourceWiseAccessEnumKeyAndEnabledTrue(
			String employeeId, ResourceEnum resourceEnumKey, ResourceWiseAccessEnum resourceWiseAccessEnumKey
	);

	List<EmployeeResourceWiseAccess> findAllByEmployeeIdAndResourceEnumKeyAndEnabledTrue(
			String employeeId, ResourceEnum resourceEnumKey
	);

	List<EmployeeResourceWiseAccess> findAllByEmployeeIdAndResourceEnumKeyAndResourceIdAndEnabledTrue(
			String employeeId, ResourceEnum resourceEnumKey, String resourceId
	);

}
