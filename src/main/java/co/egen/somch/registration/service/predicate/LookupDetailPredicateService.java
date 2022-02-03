package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.LookupDetailSearchDto;
import co.egen.somch.registration.entity.QLookupDetail;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class LookupDetailPredicateService {
	
	private final static QLookupDetail qLookupDetail = QLookupDetail.lookupDetail;
	
	public static Predicate lookupDetailSearch (LookupDetailSearchDto lookupDetailSearchDto) {
		String searchTerm = lookupDetailSearchDto.getSearchTerm();
		BooleanBuilder builder = new BooleanBuilder();
		if (!StringUtils.isEmpty(lookupDetailSearchDto.getSearchTerm())) {
			builder.or(qLookupDetail.name.containsIgnoreCase(searchTerm));
		}
		return builder;
	}
}
