package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.BranchDto;
import co.egen.somch.registration.entity.Branch;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.stream.Collectors;

public class BranchTransform {

  public static BranchDto mapBranchDto(Branch branch) {
    var branchDto = new BranchDto();
    BeanUtils.copyProperties(branch, branchDto);
    return branchDto;
  }

  public static Branch mapBranch(BranchDto branchDto) {
    var branch = new Branch();
    BeanUtils.copyProperties(branchDto, branch);
    return branch;
  }

  public static List<BranchDto> toBranchDtoList(List<Branch> branchList) {
    return branchList.stream()
        .map(branch -> mapBranchDto(branch))
        .collect(Collectors.toList());
  }
}
