package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.RoleSearchDto;
import co.egen.somch.registration.entity.QRole;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.util.CollectionUtils;

public class RolePredicateService {

  private static final QRole qRole = QRole.role;
	
	public static Predicate roleSearch (RoleSearchDto roleSearchDto) {

		BooleanBuilder builder = new BooleanBuilder();
		if (!CollectionUtils.isEmpty(roleSearchDto.getIdList())) {
			builder.or(qRole.id.in(roleSearchDto.getIdList()));
    }
    builder.and(qRole.enabled.eq(true));
		return builder;
	}
}
