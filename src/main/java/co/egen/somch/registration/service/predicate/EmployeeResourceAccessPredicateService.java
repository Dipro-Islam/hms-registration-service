package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.EmployeeResourceAccessSearchDto;
import co.egen.somch.registration.entity.QEmployeeResourceAccess;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.util.StringUtils;

public class EmployeeResourceAccessPredicateService {
	
	private static final QEmployeeResourceAccess qEmployeeResourceAccess = QEmployeeResourceAccess.employeeResourceAccess;
	
	public static Predicate employeeResourceAccessSearch (EmployeeResourceAccessSearchDto employeeResourceAccessSearchDto) {
		
		BooleanBuilder builder = new BooleanBuilder();
		
		if (!StringUtils.isEmpty(employeeResourceAccessSearchDto.getEmployeeId())) {
			builder.or(qEmployeeResourceAccess.employeeId.eq(employeeResourceAccessSearchDto.getEmployeeId()));
		}
		if (!StringUtils.isEmpty(employeeResourceAccessSearchDto.getResourceEnum())) {
			builder.or(qEmployeeResourceAccess.resourceEnum.eq(employeeResourceAccessSearchDto.getResourceEnum()));
		}
		if (!StringUtils.isEmpty(employeeResourceAccessSearchDto.getResourceId())) {
			builder.or(qEmployeeResourceAccess.resourceId.eq(employeeResourceAccessSearchDto.getResourceId()));
		}
		if (!StringUtils.isEmpty(employeeResourceAccessSearchDto.getResourceWiseAccessEnum())) {
			builder.or(qEmployeeResourceAccess.resourceWiseAccessEnum.eq(employeeResourceAccessSearchDto.getResourceWiseAccessEnum()));
		}
		builder.and(qEmployeeResourceAccess.enabled.eq(true));
		return builder;
	}
	
}
