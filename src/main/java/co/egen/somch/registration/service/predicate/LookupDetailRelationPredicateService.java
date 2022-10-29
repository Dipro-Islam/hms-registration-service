package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.LookupDetailRelationSearchDto;
import co.egen.somch.registration.entity.QLookupDetailRelation;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.util.CollectionUtils;

public class LookupDetailRelationPredicateService {
  private static final QLookupDetailRelation qLookupDetailRelation = QLookupDetailRelation.lookupDetailRelation;

  public static Predicate getLookupDetailRelationPredicate(LookupDetailRelationSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!CollectionUtils.isEmpty(searchDto.getIdList())) {
      builder.and(qLookupDetailRelation.id.in(searchDto.getIdList()));
    }

    builder.and(qLookupDetailRelation.enabled.eq(Boolean.TRUE));
    //builder.and(orBuilder);
    return builder;
  }
}
