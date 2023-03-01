package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.EmployeeDepartmentDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.EmployeeDepartmentSearchDto;
import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.service.EmployeeDepartmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/employee-department")
@Slf4j
@RequiredArgsConstructor
public class EmployeeDepartmentController {

  private final EmployeeDepartmentService employeeDepartmentService;
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping()
  public ResponseEntity<ApiResponse<EmployeeDepartmentDto>> save(@Valid @RequestBody EmployeeDepartmentDto employeeDepartmentDto) {
      return responseFactory.saveResponse("employee save success", employeeDepartmentService.save(employeeDepartmentDto));
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<EmployeeDepartmentDto>> delete(@RequestParam String employeeDepartmentId) {
      employeeDepartmentService.delete(employeeDepartmentId);
      return responseFactory.deleteResponse("employee role removed successfully" );
  }

/*  @PostMapping("/search/with-employee-and-role")
  public ResponseEntity<ApiResponse<Page<EmployeeDepartmentDto>>> searchWithEmployeeAndDepartment(
    @RequestBody EmployeeDepartmentSearchDto employeeDepartmentSearchDto) {
    try {
      if(Objects.nonNull(employeeDepartmentSearchDto.getPage())) {
        return responseFactory.getResponse(employeeDepartmentService.search(employeeDepartmentSearchDto));
      }
      return responseFactory.errorResponse("no page number error");
    } catch (Exception e) {
      log.error("Error in getting active Employee list {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }*/

  @PostMapping("/search/with-employee-and-department")
  public ResponseEntity<ApiResponse<Page<EmployeeDepartmentDto>>> searchWithEmployeeAndDepartment(
    @RequestBody EmployeeDepartmentSearchDto employeeDepartmentSearchDto) {
      return responseFactory.getResponse(employeeDepartmentService.search(employeeDepartmentSearchDto));
  }



}
