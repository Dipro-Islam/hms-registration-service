package co.egen.somch.registration.service.predicate;

import co.egen.somch.common.enums.registration_service.LookupEnum;
import co.egen.somch.registration.controller.request_dto.LookupDetailSearchDto;
import co.egen.somch.registration.entity.QLookupDetail;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;

public class LookupDetailPredicateService {

  private static final QLookupDetail qLookupDetail = QLookupDetail.lookupDetail;
	
	public static Predicate lookupDetailSearch (LookupDetailSearchDto lookupDetailSearchDto) {
		String searchTerm = lookupDetailSearchDto.getSearchTerm();
		BooleanBuilder builder = new BooleanBuilder();
		if (!StringUtils.isEmpty(lookupDetailSearchDto.getSearchTerm())) {
			builder.or(qLookupDetail.name.containsIgnoreCase(searchTerm));
			builder.or(qLookupDetail.lookupEnumValue.containsIgnoreCase(searchTerm));

      boolean isValue = Arrays.stream(LookupEnum.values()).anyMatch(t -> t.name().equals(searchTerm));
      if (isValue) {
        builder.or(qLookupDetail.lookupEnumKey.eq(LookupEnum.valueOf(searchTerm)));
      }
    }
//    builder.and(qLookupDetail.enabled.eq(true));
		return builder;
	}
}
