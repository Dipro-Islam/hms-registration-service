package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.HrShiftSearchDto;
import co.egen.somch.registration.entity.QHrShift;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class HrShiftPredicateService {

  private final static QHrShift qHrShift = QHrShift.hrShift;

  public static Predicate shiftPredicateSearch(HrShiftSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    String searchTerm = searchDto.getSearchTerm();
    if (!StringUtils.isBlank(searchTerm)) {
      BooleanBuilder orBuilder = new BooleanBuilder();
      orBuilder.or(qHrShift.hrShiftEnumValue.containsIgnoreCase(searchTerm));
      orBuilder.or(qHrShift.shortName.containsIgnoreCase(searchTerm));
      builder.and(orBuilder);
    }
    if (!StringUtils.isBlank(searchDto.getId())) {
      builder.and(qHrShift.id.eq(searchDto.getId()));
    }
    if (Objects.nonNull(searchDto.getEnabled())) {
      builder.and(qHrShift.enabled.eq(searchDto.getEnabled()));
    }
    return builder;
  }
}
