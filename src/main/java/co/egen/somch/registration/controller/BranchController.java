package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.BranchDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.BranchSearchDto;
import co.egen.somch.registration.service.BranchService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/branch", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
public class BranchController {
  private final BranchService branchService;
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<BranchDto>> save(@Valid @RequestBody BranchDto branchDto) {
    try {
      return responseFactory.saveResponse("branch save success",
          branchService.saveBranch(branchDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in branch save {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<BranchDto>>> searchBranch(@RequestBody BranchSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(branchService.searchBranchPage(searchDto));
      } else {
        return responseFactory.getResponse(branchService.searchBranchList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all branch {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
