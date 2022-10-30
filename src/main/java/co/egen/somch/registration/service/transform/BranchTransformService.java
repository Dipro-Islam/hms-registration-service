package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.BranchDto;
import co.egen.somch.common.dto.registration_service.RoomDto;
import co.egen.somch.registration.controller.request_dto.RoomWithDepartmentDto;
import co.egen.somch.registration.entity.Branch;
import co.egen.somch.registration.entity.Room;

public class BranchTransformService {

  public static BranchDto mapBranchDto(Branch branch, BranchDto branchDto) {
    return branchDto
        .setId(branch.getId())
        .setName(branch.getName())
        .setEnabled(branch.getEnabled());
  }

  public static Branch mapBranch(Branch branch, BranchDto branchDto) {
    return branch
        .setId(branchDto.getId())
        .setName(branchDto.getName());
  }
}
