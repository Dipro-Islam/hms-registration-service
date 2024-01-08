package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.EmployeeWithPasswordDto;
import co.egen.somch.common.dto.registration_service.EnumDto;
import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.api.dghs_hrm.DghsEmployee;
import co.egen.somch.registration.controller.request_dto.EmployeeSearchDto;
import co.egen.somch.registration.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/employee", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class EmployeeController extends BadRequestHandler {

  private final EmployeeService employeeService;
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping()
  public ResponseEntity<ApiResponse<EmployeeDto>> save(
    @Valid @RequestBody EmployeeWithPasswordDto employeeWithPasswordDto) {
    return responseFactory.saveResponse("employee save success",
      employeeService.saveEmployee(employeeWithPasswordDto));
  }

  @PutMapping()
  public ResponseEntity<ApiResponse<EmployeeDto>> update(
    @RequestParam("id") String id,
    @Valid @RequestBody EmployeeWithPasswordDto employeeWithPasswordDto) {
    return responseFactory.updateResponse("employee updated success",
      employeeService.updateEmployee(id, employeeWithPasswordDto));
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<Object>> delete(@RequestParam("id") String id) {
    employeeService.disableEmployee(id);
    return responseFactory.deleteResponse();
  }

  @GetMapping()
  public ResponseEntity<ApiResponse<EmployeeDto>> getById(@RequestParam("id") String id) {
    return responseFactory.getResponse(employeeService.getEmployeeById(id));
  }
  // ###use_pagination
  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<EmployeeDto>>> getAllEmployee(
    @RequestBody EmployeeSearchDto employeeSearchDto) {
    if (Objects.nonNull(employeeSearchDto.getPage())) {
      return responseFactory.getResponse(employeeService.getAllEmployeePage(employeeSearchDto));
    } else {
      return responseFactory.getResponse(employeeService.getAllEmployeeList(employeeSearchDto));
    }
  }

  // ###use_pagination
  @GetMapping("/employeeTypeList")
  public ResponseEntity<ApiResponse<List<EnumDto>>> getEmployeeTypeEnumList() {
    return responseFactory.getResponse(employeeService.getEmployeeTypeEnumList());
  }

  @PutMapping("/profile")
  public ResponseEntity<ApiResponse<EmployeeDto>> updateEmployeeProfile(
    @RequestParam("id") String id,
    @Valid @RequestBody EmployeeWithPasswordDto employeeWithPasswordDto) {
    return responseFactory.updateResponse("employee profile updated successfully",
      employeeService.updateEmployeeProfile(id, employeeWithPasswordDto));
  }

  @GetMapping("/dghs")
  public ResponseEntity<ApiResponse<EmployeeDto>> getDghsEmployeeById(@RequestParam("id") String id) {
    return responseFactory.getResponse(employeeService.getDghsEmployeeById(id));
  }

}
