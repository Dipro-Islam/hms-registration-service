package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.ApiInfoSearchDto;
import co.egen.somch.registration.entity.QApiInfo;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.util.CollectionUtils;

public class ApiInfoPredicateService {

  private static final QApiInfo qApiInfo = QApiInfo.apiInfo;
	
	public static Predicate apiInfoSearch (ApiInfoSearchDto apiInfoSearchDto) {

		BooleanBuilder builder = new BooleanBuilder();
		if (!CollectionUtils.isEmpty(apiInfoSearchDto.getIdList())) {
			builder.and(qApiInfo.id.in(apiInfoSearchDto.getIdList()));
    }
		return builder;
	}
}
