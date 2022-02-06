package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.DepartmentSearchDto;
import co.egen.somch.registration.entity.QDepartment;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class DepartmentPredicateService {
	
	private final static QDepartment qDepartment = QDepartment.department;
	
	public static Predicate departmentSearch (DepartmentSearchDto departmentSearchDto) {
		String searchTerm = departmentSearchDto.getSearchTerm();
		BooleanBuilder builder = new BooleanBuilder();
		if (StringUtils.isNotEmpty(departmentSearchDto.getSearchTerm())) {
			builder.or(qDepartment.name.containsIgnoreCase(searchTerm));
			builder.or(qDepartment.departmentParentId.containsIgnoreCase(searchTerm));
		}
		builder.and(qDepartment.enabled.eq(true));
		return builder;
	}
}
