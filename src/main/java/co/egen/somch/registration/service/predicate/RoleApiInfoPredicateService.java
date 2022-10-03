package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.RoleApiInfoSearchDto;
import co.egen.somch.registration.entity.QRoleApiInfo;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.util.CollectionUtils;

public class RoleApiInfoPredicateService {

  private static final QRoleApiInfo qRoleApiInfo = QRoleApiInfo.roleApiInfo;
	
	public static Predicate roleApiInfoSearch (RoleApiInfoSearchDto roleApiInfoSearchDto) {

		BooleanBuilder builder = new BooleanBuilder();
		if (!CollectionUtils.isEmpty(roleApiInfoSearchDto.getIdList())) {
			builder.and(qRoleApiInfo.id.in(roleApiInfoSearchDto.getIdList()));
    }
    builder.and(qRoleApiInfo.enabled.eq(true));
		return builder;
	}
}
