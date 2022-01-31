package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.DepatmentSearchDto;
import co.egen.somch.registration.entity.QDepartment;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class DepartmentPredicateService {
	
	private final static QDepartment qDepartment = QDepartment.department;
	
	public static Predicate departmentSearch (DepatmentSearchDto depatmentSearchDto) {
		String searchTerm = depatmentSearchDto.getSearchTerm();
		BooleanBuilder builder = new BooleanBuilder();
		if (!StringUtils.isEmpty(depatmentSearchDto.getSearchTerm())) {
			builder.or(qDepartment.name.containsIgnoreCase(searchTerm));
			builder.or(qDepartment.departmentParentId.containsIgnoreCase(searchTerm));
		}
		return builder;
	}
}
