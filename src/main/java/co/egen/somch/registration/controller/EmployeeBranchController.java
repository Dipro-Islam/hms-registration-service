package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.EmployeeBranchDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.EmployeeBranchSearchDto;
import co.egen.somch.registration.service.EmployeeBranchService;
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
@RequestMapping(path = "/employeeBranch", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
public class EmployeeBranchController {
  private final EmployeeBranchService employeeBranchService;
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<EmployeeBranchDto>> save(@Valid @RequestBody EmployeeBranchDto employeeBranchDto) {
    try {
      return responseFactory.saveResponse("branch save success",
          employeeBranchService.saveEmployeeBranch(employeeBranchDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in employee branch save {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<EmployeeBranchDto>>> searchBranch(@RequestBody EmployeeBranchSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(employeeBranchService.searchEmployeeBranchPage(searchDto));
      } else {
        return responseFactory.getResponse(employeeBranchService.searchEmployeeBranchList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all employee branch {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
