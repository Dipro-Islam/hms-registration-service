package co.egen.somch.registration.service.query;

import co.egen.somch.common.dto.registration_service.BranchDto;
import co.egen.somch.registration.controller.request_dto.BranchSearchDto;
import co.egen.somch.registration.entity.Branch;
import co.egen.somch.registration.entity.QBranch;
import co.egen.somch.registration.service.enums.BranchSortKey;
import co.egen.somch.registration.service.transform.BranchTransform;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.registration.service.predicate.BranchPredicateService.getBranchPredicate;

@Service
@RequiredArgsConstructor
@Slf4j
public class BranchQueryService {

  private final EntityManager entityManager;


  public Page<BranchDto> searchBranchPage (BranchSearchDto searchDto) {
    Predicate predicate = getBranchPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, BranchSortKey.sortKeyMap);
    final QBranch qBranch = QBranch.branch;
    final JPAQuery<Branch> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Branch.class));
    List<Branch> branchList = querydsl.applySorting(pageable.getSort(), query).from(qBranch)
        .where(predicate)
        .fetch();

    List<BranchDto> resultList = BranchTransform.toBranchDtoList(branchList);

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public List<Branch> searchBranchList(BranchSearchDto searchDto) {
    Predicate predicate = getBranchPredicate(searchDto);
    final QBranch qBranch = QBranch.branch;
    final JPAQuery<Branch> query = new JPAQuery<>(entityManager);
    return query.from(qBranch)
        .where(predicate)
        .fetch();
  }
}
