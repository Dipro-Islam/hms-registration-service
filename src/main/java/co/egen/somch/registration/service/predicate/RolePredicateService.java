package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.RoleSearchDto;
import co.egen.somch.registration.entity.QRole;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.util.CollectionUtils;

import java.util.Objects;

public class RolePredicateService {

  private static final QRole qRole = QRole.role;
	
	public static Predicate roleSearch (RoleSearchDto roleSearchDto) {

		BooleanBuilder builder = new BooleanBuilder();

		if (!CollectionUtils.isEmpty(roleSearchDto.getIdList())) {
			builder.or(qRole.id.in(roleSearchDto.getIdList()));
    }
		if (!CollectionUtils.isEmpty(roleSearchDto.getNameList())) {
			builder.or(qRole.name.in(roleSearchDto.getNameList()));
    }

		if (!Objects.isNull(roleSearchDto.getEnabled())) {
			builder.or(qRole.enabled.eq(roleSearchDto.getEnabled()));
    }

		return builder;
	}
}
