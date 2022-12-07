package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.BranchSearchDto;
import co.egen.somch.registration.entity.QBranch;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

import java.util.Objects;
import java.util.Optional;

public class BranchPredicateService {

  private final static QBranch branch = QBranch.branch;

  public static Predicate getBranchPredicate(BranchSearchDto searchDto) {

    BooleanBuilder builder = new BooleanBuilder();

    if (Objects.nonNull(searchDto.getId())) {
      builder.and(branch.id.eq(searchDto.getId()));
    }
    if (Objects.nonNull(searchDto.getName())) {
      builder.and(branch.name.containsIgnoreCase(searchDto.getName()));
    }
    Optional.ofNullable(searchDto.getEnabled())
        .ifPresent(itm-> builder.and(branch.enabled.eq(itm)));
    return builder;
  }
}
