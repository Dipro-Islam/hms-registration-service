package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.BranchDto;
import co.egen.somch.registration.controller.request_dto.BranchSearchDto;
import co.egen.somch.registration.entity.Branch;
import co.egen.somch.registration.repository.BranchRepository;
import co.egen.somch.registration.service.query.BranchQueryService;
import co.egen.somch.registration.service.transform.BranchTransform;
import co.egen.somch.registration.service.validator.BranchValidatorService;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
@AllArgsConstructor
public class BranchService {

  private final BranchRepository branchRepository;
  private final BranchValidatorService branchValidatorService;
  private final BranchQueryService branchQueryService;

  @org.springframework.transaction.annotation.Transactional
  public BranchDto saveBranch(BranchDto branchDto) {
    branchValidatorService.isBranchNameExistsThrow(branchDto.getName());
    Branch branch = BranchTransform.mapBranch(branchDto);
    branchRepository.save(branch);
    return BranchTransform.mapBranchDto(branch);
  }

  @org.springframework.transaction.annotation.Transactional
  public BranchDto updateBranch(BranchDto branchDto) {

    Branch branch = branchValidatorService.ifValidReturnOrThrow(branchDto.getId());
    branchValidatorService.isBranchNameDuplicateFoundThrow(branchDto,branch);
    BeanUtils.copyProperties(branchDto, branch);
    branchRepository.save(branch);
    return BranchTransform.mapBranchDto(branch);
  }

  @org.springframework.transaction.annotation.Transactional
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
