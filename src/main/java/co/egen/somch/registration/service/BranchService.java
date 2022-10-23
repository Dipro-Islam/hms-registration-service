package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.BranchDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.controller.request_dto.BranchSearchDto;
import co.egen.somch.registration.entity.Branch;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.QBranch;
import co.egen.somch.registration.repository.BranchRepository;
import co.egen.somch.registration.service.enums.BranchSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.registration.service.predicate.BranchPredicateService.getBranchPredicate;
import static co.egen.somch.registration.service.transform.BranchTransformService.mapBranch;
import static co.egen.somch.registration.service.transform.BranchTransformService.mapBranchDto;

@Service
@AllArgsConstructor
public class BranchService {
  private final EntityManager entityManager;
  private final BranchRepository branchRepository;

  @Transactional
  public BranchDto saveBranch(BranchDto branchDto) {
    Branch branch = branchRepository.save(mapBranch(new Branch(), branchDto));
    return mapBranchDto(branch, branchDto);
  }

  @Transactional
  public BranchDto updateBranch(BranchDto branchDto) {
    Branch branch = branchRepository.save(mapBranch(new Branch(), branchDto));
    return mapBranchDto(branch, branchDto);
  }

  @Transactional
  public void disableBranch(String id) {
    Optional<Branch> branchOptional = branchRepository.findById(id);
    if (branchOptional.isEmpty()) {
      throw new NotFoundException(String.format("Branch not found with id [%s]", id));
    }
    branchOptional.ifPresent(branch -> {
      branch.setEnabled(false);
      branchRepository.save(branch);
    });
  }

  public Page<BranchDto> searchBranchPage(BranchSearchDto searchDto) {
    Predicate predicate = getBranchPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, BranchSortKey.sortKeyMap);
    final QBranch qBranch = QBranch.branch;
    final JPAQuery<Branch> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Branch.class));
    List<Branch> branchList = querydsl.applySorting(pageable.getSort(), query).from(qBranch)
        .where(predicate)
        .fetch();
    List<BranchDto> resultList = branchList.stream()
        .map(branch -> mapBranchDto(branch, new BranchDto()))
        .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<BranchDto> searchBranchList(BranchSearchDto searchDto) {
    Predicate predicate = getBranchPredicate(searchDto);
    final QBranch qBranch = QBranch.branch;
    final JPAQuery<Branch> query = new JPAQuery<>(entityManager);
    List<Branch> branchList = query.from(qBranch)
        .where(predicate)
        .fetch();
    List<BranchDto> resultList = branchList.stream()
        .map(branch -> mapBranchDto(branch, new BranchDto()))
        .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }
}
