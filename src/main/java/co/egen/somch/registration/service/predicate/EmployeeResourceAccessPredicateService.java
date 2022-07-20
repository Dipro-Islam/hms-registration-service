package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.EmployeeResourceAccessSearchDto;
import co.egen.somch.registration.entity.QEmployeeResourceAccess;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

public class EmployeeResourceAccessPredicateService {
	
	private static final QEmployeeResourceAccess qEmployeeResourceAccess = QEmployeeResourceAccess.employeeResourceAccess;
	
	public static Predicate employeeResourceAccessSearch (EmployeeResourceAccessSearchDto employeeResourceAccessSearchDto) {
		
		BooleanBuilder builder = new BooleanBuilder();
		
		/*String searchTerm = employeeResourceAccessSearchDto.getSearchTerm();
		if (!StringUtils.isEmpty(employeeResourceAccessSearchDto.getSearchTerm())) {
			builder.or(qEmployeeResourceAccess.name.containsIgnoreCase(searchTerm));
			builder.or(qLookupDetail.lookupEnumValue.containsIgnoreCase(searchTerm));
			
			boolean isValue = Arrays.stream(LookupEnum.values()).anyMatch(t -> t.name().equals(searchTerm));
			if (isValue) {
				builder.or(qLookupDetail.lookupEnumKey.eq(LookupEnum.valueOf(searchTerm)));
			}
		}*/
		builder.and(qEmployeeResourceAccess.enabled.eq(true));
		return builder;
	}
	
}
