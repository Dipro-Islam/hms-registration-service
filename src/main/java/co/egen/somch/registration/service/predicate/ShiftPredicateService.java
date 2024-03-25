package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.ShiftSearchDto;
import co.egen.somch.registration.entity.QShift;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class ShiftPredicateService {

  private final static QShift shift = QShift.shift;

  public static Predicate shiftPredicateSearch(ShiftSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    String searchTerm = searchDto.getSearchTerm();
    if (!StringUtils.isBlank(searchTerm)) {
      BooleanBuilder orBuilder = new BooleanBuilder();
      orBuilder.or(shift.shiftName.containsIgnoreCase(searchTerm));
      orBuilder.or(shift.shortName.containsIgnoreCase(searchTerm));
      builder.and(orBuilder);
    }
    if (!StringUtils.isBlank(searchDto.getId())) {
      builder.and(shift.id.eq(searchDto.getId()));
    }
    if (Objects.nonNull(searchDto.getEnabled())) {
      builder.and(shift.enabled.eq(searchDto.getEnabled()));
    }
    return builder;
  }
}
