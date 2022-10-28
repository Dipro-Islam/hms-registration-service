package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.ApiInfoSearchByRoleApiInfoDto;
import co.egen.somch.registration.controller.request_dto.ApiInfoSearchDto;
import co.egen.somch.registration.entity.QApiInfo;
import co.egen.somch.registration.entity.QRoleApiInfo;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.util.CollectionUtils;

public class ApiInfoPredicateService {

  private static final QApiInfo qApiInfo = QApiInfo.apiInfo;
  private static final QRoleApiInfo qRoleApiInfo= QRoleApiInfo.roleApiInfo;

	public static Predicate apiInfoSearch (ApiInfoSearchDto apiInfoSearchDto) {

		BooleanBuilder builder = new BooleanBuilder();
		if (!CollectionUtils.isEmpty(apiInfoSearchDto.getIdList())) {
			builder.and(qApiInfo.id.in(apiInfoSearchDto.getIdList()));
    }
		return builder;
	}

	public static Predicate apiInfoSearchByRoleApiInfo(ApiInfoSearchByRoleApiInfoDto apiInfoSearchByRoleApiInfoDto) {

		BooleanBuilder builder = new BooleanBuilder();
		if (!CollectionUtils.isEmpty(apiInfoSearchByRoleApiInfoDto.getRoleApiInfoDtoIdList())) {
			builder.and(qRoleApiInfo.id.in(apiInfoSearchByRoleApiInfoDto.getRoleApiInfoDtoIdList()));
    }
		if (!CollectionUtils.isEmpty(apiInfoSearchByRoleApiInfoDto.getRoleIdList())) {
			builder.and(qRoleApiInfo.roleId.in(apiInfoSearchByRoleApiInfoDto.getRoleIdList()));
    }
		return builder;
	}
}
