package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.registration.entity.QEmployeeResourceWiseAccess;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.util.StringUtils;

public class EmployeeResourceWiseAccessPredicateService {
	
	private static final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
	
	public static Predicate employeeResourceAccessSearch (EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {
		
		BooleanBuilder builder = new BooleanBuilder();
		
		if (!StringUtils.isEmpty(employeeResourceWiseAccessSearchDto.getEmployeeId())) {
			builder.or(qEmployeeResourceWiseAccess.employeeId.eq(employeeResourceWiseAccessSearchDto.getEmployeeId()));
		}
		if (!StringUtils.isEmpty(employeeResourceWiseAccessSearchDto.getResourceId())) {
			builder.or(qEmployeeResourceWiseAccess.resourceId.eq(employeeResourceWiseAccessSearchDto.getResourceId()));
		}
		if (!StringUtils.isEmpty(employeeResourceWiseAccessSearchDto.getResourceEnumKey())) {
			builder.or(qEmployeeResourceWiseAccess.resourceEnumKey.eq(employeeResourceWiseAccessSearchDto.getResourceEnumKey()));
		}
		if (!StringUtils.isEmpty(employeeResourceWiseAccessSearchDto.getResourceEnumValue())) {
			builder.or(qEmployeeResourceWiseAccess.resourceEnumValue.eq(employeeResourceWiseAccessSearchDto.getResourceEnumValue()));
		}
		if (!StringUtils.isEmpty(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKey())) {
			builder.or(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.eq(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKey()));
		}
		if (!StringUtils.isEmpty(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumValue())) {
			builder.or(qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue.eq(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumValue()));
		}
		builder.and(qEmployeeResourceWiseAccess.enabled.eq(true));
		return builder;
	}
	
}
