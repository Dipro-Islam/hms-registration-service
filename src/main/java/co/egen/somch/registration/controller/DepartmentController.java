package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.DepartmentSearchDto;
import co.egen.somch.registration.service.DepartmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/department")
@Slf4j
@AllArgsConstructor
@Tag(name = "DepartmentController", description = "DepartmentController description")
public class DepartmentController {

  private final ApiResponseEntityFactory responseFactory;
  private final DepartmentService departmentService;

  @Operation(summary = "save department")
  @ApiResponses(value = {
    @io.swagger.v3.oas.annotations.responses.ApiResponse(
      responseCode = "200", description = "Successfully retrieved list"),
    @io.swagger.v3.oas.annotations.responses.ApiResponse(
      responseCode = "401", description = "You are not authorized to view the resource")
  }
  )
  @PostMapping()
  public ResponseEntity<ApiResponse<DepartmentDto>> save(@Valid @RequestBody DepartmentDto departmentDto) {
    return responseFactory.saveResponse("save success", departmentService.saveDepartment(departmentDto));
  }

  @PutMapping()
  public ResponseEntity<ApiResponse<DepartmentDto>> update(
    @RequestParam("id") String id,
    @Valid @RequestBody DepartmentDto departmentDto) {
    return responseFactory.updateResponse("updated successfully",
      departmentService.updateDepartment(id, departmentDto));
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<Object>> delete(@RequestParam("id") String id) {
    departmentService.disableDepartment(id);
    return responseFactory.deleteResponse();
  }

  // ###use_pagination
  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<DepartmentDto>>> searchDepartment(
    @RequestBody DepartmentSearchDto departmentSearchDto) {
    if (Objects.nonNull(departmentSearchDto.getPage())) {
      return responseFactory.getResponse(departmentService.searchDepartment(departmentSearchDto));
    } else {
      return responseFactory.getResponse(departmentService.getAllDepartmentPage(departmentSearchDto));
    }
  }
  // ###use_pagination
  @PostMapping("/patient/search")
  public ResponseEntity<ApiResponse<Page<DepartmentDto>>> searchDepartmentForPatient(
    @RequestBody DepartmentSearchDto departmentSearchDto) {
    if (Objects.nonNull(departmentSearchDto.getPage())) {
      return responseFactory.getResponse(departmentService.searchDepartment(departmentSearchDto));
    } else {
      return responseFactory.getResponse(departmentService.getAllDepartmentPage(departmentSearchDto));
    }
  }


}
