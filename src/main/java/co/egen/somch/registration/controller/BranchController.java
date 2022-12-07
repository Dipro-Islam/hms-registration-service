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
import org.springframework.web.bind.annotation.*;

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
  public ResponseEntity<ApiResponse<BranchDto>> save(@Valid @RequestBody BranchDto branchDto) {
    try {
      return responseFactory.saveResponse("branch save success",
          branchService.saveBranch(branchDto));
    } catch (IllegalArgumentException e) {
      log.error("{}", e.getMessage());
      return responseFactory.errorResponse(e.getMessage());
    } catch (Exception e) {
      log.error("Error in BranchController::save {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping()
  public ResponseEntity<ApiResponse<BranchDto>> update(
          @Valid @RequestBody BranchDto branchDto) {
    try {
      return responseFactory.updateResponse("updated successfully",
              branchService.updateBranch(branchDto));
    } catch (IllegalArgumentException e) {
      log.error("{}", e.getMessage());
      return responseFactory.errorResponse(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in BranchController::update {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<Object>> delete(@RequestParam("id") String id) {
    try {
      branchService.disableBranch(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.errorResponse(e.getMessage());
    } catch (Exception e) {
      log.error("Error in BranchController::delete {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<BranchDto>>> searchBranch(@RequestBody BranchSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(branchService.searchBranchPage(searchDto));
      }
      return responseFactory.getResponse(branchService.searchBranchList(searchDto));
    } catch (Exception e) {
      log.error("Error in BranchController::searchBranch {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
