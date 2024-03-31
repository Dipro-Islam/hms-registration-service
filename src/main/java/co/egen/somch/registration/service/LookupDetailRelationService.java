package co.egen.somch.registration.service;


import co.egen.somch.common.dto.LookupDetailRelationDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.registration.controller.request_dto.LookupDetailRelationSearchDto;
import co.egen.somch.registration.entity.LookupDetailRelation;
import co.egen.somch.registration.entity.QLookupDetailRelation;
import co.egen.somch.registration.repository.LookupDetailRelationRepository;
import co.egen.somch.registration.service.enums.LookupDetailRelationSortKey;
import co.egen.somch.registration.service.predicate.LookupDetailRelationPredicateService;
import co.egen.somch.registration.service.transform.LookupDetailRelationTransform;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.common.utill.PageSortUtil.getSort;

@Service
@AllArgsConstructor
public class LookupDetailRelationService {

  private final EntityManager entityManager;
  private final LookupDetailRelationRepository lookupDetailRelationRepository;

  @org.springframework.transaction.annotation.Transactional
  public LookupDetailRelationDto save(LookupDetailRelationDto lookupDetailRelationDto) {

    final QLookupDetailRelation qLookupDetailRelation = QLookupDetailRelation.lookupDetailRelation;
    final JPAQuery<LookupDetailRelation> query = new JPAQuery<>(entityManager);
    var lookupDetailRelationT = query.from(qLookupDetailRelation)
      .where(
        qLookupDetailRelation.lookupDetailId1.eq(lookupDetailRelationDto.getLookupDetailId1())
          .and(qLookupDetailRelation.lookupDetailId2.eq(lookupDetailRelationDto.getLookupDetailId2()))
      )
      .fetchFirst();
    if (!Objects.isNull(lookupDetailRelationT)) {
      throw new UserInformException("Already have this relationship");
    }

    LookupDetailRelation lookupDetailRelation = LookupDetailRelationTransform
      .toLookupDetailRelation(lookupDetailRelationDto);
    return LookupDetailRelationTransform.toLookupDetailRelationDto(
      lookupDetailRelationRepository.save(lookupDetailRelation));
  }

  @org.springframework.transaction.annotation.Transactional
  public LookupDetailRelationDto update(LookupDetailRelationDto lookupDetailRelationDto) {
    final QLookupDetailRelation qLookupDetailRelation = QLookupDetailRelation.lookupDetailRelation;
    final JPAQuery<LookupDetailRelation> query = new JPAQuery<>(entityManager);
    var lookupDetailRelationT = query.from(qLookupDetailRelation)
      .where(
        qLookupDetailRelation.lookupDetailId1.eq(lookupDetailRelationDto.getLookupDetailId1())
          .and(qLookupDetailRelation.lookupDetailId2.eq(lookupDetailRelationDto.getLookupDetailId2()))
      )
      .fetchFirst();
    if (!Objects.isNull(lookupDetailRelationT)) {
      throw new UserInformException("Already have this relationship");
    }
    LookupDetailRelation lookupDetailRelation = validateLookupDetailRelation(lookupDetailRelationDto.getId());
    BeanUtils.copyProperties(lookupDetailRelationDto, lookupDetailRelation);
    lookupDetailRelation.setId(lookupDetailRelationDto.getId());
    lookupDetailRelationRepository.save(lookupDetailRelation);
    BeanUtils.copyProperties(lookupDetailRelation, lookupDetailRelationDto);
    return lookupDetailRelationDto;
  }

  @org.springframework.transaction.annotation.Transactional
  public void disable(String id) {
    LookupDetailRelation lookupDetailRelation = validateLookupDetailRelation(id);
    lookupDetailRelation.setEnabled(false);
    lookupDetailRelationRepository.save(lookupDetailRelation);
  }

  public LookupDetailRelation validateLookupDetailRelation(String id) {
    Objects.requireNonNull(id);
    return lookupDetailRelationRepository.findById(id)
      .orElseThrow(() -> new UserInformException(String.format("LookupDetailRelation not found with id: [%s]", id)));
  }

  public Page<LookupDetailRelationDto> searchPage(LookupDetailRelationSearchDto searchDto) {
    Predicate predicate = LookupDetailRelationPredicateService.getLookupDetailRelationPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, LookupDetailRelationSortKey.sortKeyMap);
    final QLookupDetailRelation qLookupDetailRelation = QLookupDetailRelation.lookupDetailRelation;
    final JPAQuery<LookupDetailRelation> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(LookupDetailRelation.class));
    var lookupDetailRelationList = querydsl.applySorting(pageable.getSort(), query)
      .from(qLookupDetailRelation)
      .where(predicate)
      .orderBy(qLookupDetailRelation.createdBy.desc())
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<LookupDetailRelationDto> resultList = lookupDetailRelationList.stream()
      .map(LookupDetailRelationTransform::toLookupDetailRelationDto)
      .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<LookupDetailRelationDto> searchList(LookupDetailRelationSearchDto searchDto) {
    Predicate predicate = LookupDetailRelationPredicateService.getLookupDetailRelationPredicate(searchDto);
    Sort sort = getSort(searchDto, LookupDetailRelationSortKey.sortKeyMap);
    final QLookupDetailRelation qLookupDetailRelation = QLookupDetailRelation.lookupDetailRelation;
    final JPAQuery<LookupDetailRelation> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(LookupDetailRelation.class));
    var lookupDetailRelationList = querydsl.applySorting(sort, query)
      .from(qLookupDetailRelation)
      .where(predicate)
      .fetch();
    List<LookupDetailRelationDto> resultList = lookupDetailRelationList.stream()
      .map(LookupDetailRelationTransform::toLookupDetailRelationDto)
      .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

}
