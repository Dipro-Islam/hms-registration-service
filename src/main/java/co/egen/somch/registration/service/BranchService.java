package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.BranchDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.controller.request_dto.BranchSearchDto;
import co.egen.somch.registration.entity.Branch;
import co.egen.somch.registration.entity.QBranch;
import co.egen.somch.registration.repository.BranchRepository;
import co.egen.somch.registration.service.enums.BranchSortKey;
import co.egen.somch.registration.service.query.BranchQueryService;
import co.egen.somch.registration.service.transform.BranchTransform;
import co.egen.somch.registration.service.validator.BranchValidatorService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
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
import static co.egen.somch.registration.service.transform.BranchTransform.mapBranch;
import static co.egen.somch.registration.service.transform.BranchTransform.mapBranchDto;

@Service
@AllArgsConstructor
public class BranchService {

  private final BranchRepository branchRepository;
  private final BranchValidatorService branchValidatorService;
  private final BranchQueryService branchQueryService;

  @Transactional
  public BranchDto saveBranch(BranchDto branchDto) {
    branchValidatorService.isBranchNameExistsThrow(branchDto.getName());
    Branch branch = BranchTransform.mapBranch(branchDto);
    branchRepository.save(branch);
    return BranchTransform.mapBranchDto(branch);
  }

  @Transactional
  public BranchDto updateBranch(BranchDto branchDto) {

    Branch branch = branchValidatorService.ifValidReturnOrThrow(branchDto.getId());
    branchValidatorService.isBranchNameDuplicateFoundThrow(branchDto,branch);
    BeanUtils.copyProperties(branchDto, branch);
    branchRepository.save(branch);
    return BranchTransform.mapBranchDto(branch);
  }

  @Transactional
  public void disableBranch(String id) {
    Branch branch = branchValidatorService.ifValidReturnOrThrow(id);
    branch.setEnabled(false);
    branchRepository.save(branch);
  }

  public Page<BranchDto> searchBranchPage(BranchSearchDto searchDto) {

    return branchQueryService.searchBranchPage(searchDto);
  }

  public Page<BranchDto> searchBranchList(BranchSearchDto searchDto) {

    List<Branch> branchList = branchQueryService.searchBranchList(searchDto);
    List<BranchDto> resultList = BranchTransform.toBranchDtoList(branchList);
    return new PageImpl<>(resultList);
  }
}
