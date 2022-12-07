package co.egen.somch.registration.service.validator;

import co.egen.somch.common.dto.registration_service.BranchDto;
import co.egen.somch.registration.entity.Branch;
import co.egen.somch.registration.repository.BranchRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
@Slf4j
public class BranchValidatorService {

  private final BranchRepository branchRepository;

  public Branch ifValidReturnOrThrow(String id) {
    Objects.requireNonNull(id);
    return branchRepository.findById(id)
        .orElseThrow(()-> new IllegalArgumentException(String
            .format("Branch not found with id [%s]", id)));
  }

  public boolean isBranchNameExists(String name) {
    Objects.requireNonNull(name);
    return branchRepository.findByNameEqualsIgnoreCase(name).isPresent();
  }

  public void isBranchNameExistsThrow(String name) {
    Objects.requireNonNull(name);
    if(isBranchNameExists(name)) {
      throw new IllegalArgumentException(String
          .format("Branch name exist [%s]", name));
    }
  }

  public void isBranchNameDuplicateFoundThrow(BranchDto branchDto, Branch branch) {
    if (isBranchNameExists(branchDto.getName()) &&
        ! branchDto.getName().equals(branch.getName())) {
      throw new IllegalArgumentException(String
          .format("Branch name [%s] already exists", branchDto.getName()));
    }
  }
}
