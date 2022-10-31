package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.EmployeeRoleWithEmployeeAndRoleSearchDto;
import co.egen.somch.registration.entity.QEmployeeRole;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.util.CollectionUtils;

public class EmployeeRolePredicateService {

  private static final QEmployeeRole qEmployeeRole = QEmployeeRole.employeeRole;
	
	public static Predicate employeeRoleSearch (EmployeeRoleWithEmployeeAndRoleSearchDto employeeRoleSearchDto) {

		BooleanBuilder builder = new BooleanBuilder();
		if (!CollectionUtils.isEmpty(employeeRoleSearchDto.getIdList())) {
			builder.and(qEmployeeRole.id.in(employeeRoleSearchDto.getIdList()));
    }
		if (!CollectionUtils.isEmpty(employeeRoleSearchDto.getEmployeeIdList())) {
			builder.and(qEmployeeRole.employeeId.in(employeeRoleSearchDto.getEmployeeIdList()));
    }
		if (!CollectionUtils.isEmpty(employeeRoleSearchDto.getRoleIdList())) {
			builder.and(qEmployeeRole.roleId.in(employeeRoleSearchDto.getRoleIdList()));
    }
    builder.and(qEmployeeRole.enabled.eq(true));
		return builder;
	}

}
