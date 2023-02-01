package co.egen.somch.registration.service.predicate;

import co.egen.somch.common.enums.registration_service.LookupEnum;
import co.egen.somch.registration.controller.request_dto.LookupDetailSearchDto;
import co.egen.somch.registration.entity.QLookupDetail;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.ObjectUtils;

import java.util.Arrays;
import java.util.Objects;

public class LookupDetailPredicateService {

  private static final QLookupDetail qLookupDetail = QLookupDetail.lookupDetail;

  public static Predicate lookupDetailSearch(LookupDetailSearchDto lookupDetailSearchDto) {
    String searchTerm = lookupDetailSearchDto.getSearchTerm();
    BooleanBuilder builder = new BooleanBuilder();
    if (StringUtils.isNotEmpty(lookupDetailSearchDto.getSearchTerm())) {
      builder.and(qLookupDetail.name.containsIgnoreCase(searchTerm));
    }

    if (Objects.nonNull(lookupDetailSearchDto.getLookupEnumKey())) {
      builder.and(qLookupDetail.lookupEnumKey.eq(lookupDetailSearchDto.getLookupEnumKey()));
    }
    if (Objects.nonNull(lookupDetailSearchDto.getEnabled())) {
      builder.and(qLookupDetail.enabled.eq(lookupDetailSearchDto.getEnabled()));
    }
//    builder.and(qLookupDetail.enabled.eq(true));
    return builder;
  }
}
