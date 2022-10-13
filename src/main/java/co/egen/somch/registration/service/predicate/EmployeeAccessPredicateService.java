package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.EmployeeAccessSearchDto;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.registration.entity.QEmployeeAccess;
import co.egen.somch.registration.entity.QEmployeeResourceWiseAccess;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.util.StringUtils;

public class EmployeeAccessPredicateService {
	
	private static final QEmployeeAccess qEmployeeAccess = QEmployeeAccess.employeeAccess;
	
	public static Predicate employeeAccessSearch (EmployeeAccessSearchDto employeeAccessSearchDto) {
		BooleanBuilder builder = new BooleanBuilder();
		if (CollectionUtils.isNotEmpty(employeeAccessSearchDto.getEmployeeIdList())) {
			builder.or(qEmployeeAccess.employeeId.in(employeeAccessSearchDto.getEmployeeIdList()));
		}
		/*if (CollectionUtils.isNotEmpty(employeeAccessSearchDto.getAccessEnumKeyList())) {
			builder.or(qEmployeeAccess.acc.in(employeeAccessSearchDto.getAccessEnumKeyList()));
		}*/
		builder.and(qEmployeeAccess.enabled.eq(true));
		return builder;
	}
	
}
