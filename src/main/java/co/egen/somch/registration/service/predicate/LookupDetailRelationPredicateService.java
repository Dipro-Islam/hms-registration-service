package co.egen.somch.registration.service.predicate;

import co.egen.somch.common.enums.LookupEnumRelationEnum;
import co.egen.somch.common.enums.ModuleEnum;
import co.egen.somch.registration.controller.request_dto.LookupDetailRelationSearchDto;
import co.egen.somch.registration.entity.QLookupDetailRelation;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.List;

public class LookupDetailRelationPredicateService {
  private static final QLookupDetailRelation qLookupDetailRelation = QLookupDetailRelation.lookupDetailRelation;

  public static Predicate getLookupDetailRelationPredicate(LookupDetailRelationSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!CollectionUtils.isEmpty(searchDto.getIdList())) {
      builder.and(qLookupDetailRelation.id.in(searchDto.getIdList()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getLookupEnumRelationEnumKeyList())) {
      builder.and(qLookupDetailRelation.lookupEnumRelationEnumKey.in(searchDto.getLookupEnumRelationEnumKeyList()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getModuleEnumKey1List())) {
      builder.and(qLookupDetailRelation.moduleEnumKey1.in(searchDto.getModuleEnumKey1List()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getLookupEnumValue1List())) {
      builder.and(qLookupDetailRelation.lookupEnumValue1.in(searchDto.getLookupEnumValue1List()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getLookupDetailId1List())) {
      builder.and(qLookupDetailRelation.lookupDetailId1.in(searchDto.getLookupDetailId1List()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getLookupDetailName1List())) {
      builder.and(qLookupDetailRelation.lookupDetailName1.in(searchDto.getLookupDetailName1List()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getModuleEnumKey2List())) {
      builder.and(qLookupDetailRelation.moduleEnumKey2.in(searchDto.getModuleEnumKey2List()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getLookupEnumValue2List())) {
      builder.and(qLookupDetailRelation.lookupEnumValue2.in(searchDto.getLookupEnumValue2List()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getLookupDetailId2List())) {
      builder.and(qLookupDetailRelation.lookupDetailId2.in(searchDto.getLookupDetailId2List()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getLookupDetailName2List())) {
      builder.and(qLookupDetailRelation.lookupDetailName2.in(searchDto.getLookupDetailName2List()));
    }

    if(StringUtils.isNotEmpty(searchDto.getSearchTerm())) {
      var searchTerm = searchDto.getSearchTerm().trim();
      BooleanBuilder orBuilder = new BooleanBuilder();
      orBuilder.or(qLookupDetailRelation.lookupEnumRelationEnumKey.stringValue().containsIgnoreCase(searchTerm));
      orBuilder.or(qLookupDetailRelation.moduleEnumKey1.stringValue().containsIgnoreCase(searchTerm));
      orBuilder.or(qLookupDetailRelation.lookupEnumValue1.containsIgnoreCase(searchTerm));
      orBuilder.or(qLookupDetailRelation.lookupDetailId1.containsIgnoreCase(searchTerm));
      orBuilder.or(qLookupDetailRelation.lookupDetailName1.containsIgnoreCase(searchTerm));
      orBuilder.or(qLookupDetailRelation.moduleEnumKey2.stringValue().containsIgnoreCase(searchTerm));
      orBuilder.or(qLookupDetailRelation.lookupEnumValue2.containsIgnoreCase(searchTerm));
      orBuilder.or(qLookupDetailRelation.lookupDetailId2.containsIgnoreCase(searchTerm));
      orBuilder.or(qLookupDetailRelation.lookupDetailName2.containsIgnoreCase(searchTerm));
      builder.and(orBuilder);
    }
    return builder.and(qLookupDetailRelation.enabled.eq(Boolean.TRUE));
  }
}
