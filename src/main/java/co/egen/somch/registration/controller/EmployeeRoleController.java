package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.EmployeeRoleWithEmployeeAndRoleSearchDto;
import co.egen.somch.registration.dto.acl.EmployeeRoleDto;
import co.egen.somch.registration.service.EmployeeRoleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/employee-role")
@Slf4j
@RequiredArgsConstructor
public class EmployeeRoleController {

  private final EmployeeRoleService employeeRoleService;
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping()
  public ResponseEntity<ApiResponse<EmployeeRoleDto>> save(@Valid @RequestBody EmployeeRoleDto employeeRoleDto) {
    return responseFactory.saveResponse(
      "employee save success", employeeRoleService.save(employeeRoleDto));

  }

  @PostMapping("/saveEmployeeWithSystemAdminRole")
  public ResponseEntity<ApiResponse<EmployeeRoleDto>> saveEmployeeWithSystemAdminRole(
    @Valid @RequestBody EmployeeRoleDto employeeRoleDto) {
    return responseFactory.saveResponse(
      "employee save success", employeeRoleService.saveEmployeeWithSystemAdminRole(employeeRoleDto));
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<EmployeeRoleDto>> delete(@RequestParam String employeeRoleId) {
    employeeRoleService.delete(employeeRoleId);
    return responseFactory.deleteResponse("employee role removed successfully");
  }

  @PostMapping("/search/with-employee-and-role")
  public ResponseEntity<ApiResponse<Page<EmployeeRoleDto>>> searchWithEmployeeAndRole(
    @RequestBody EmployeeRoleWithEmployeeAndRoleSearchDto employeeRoleWithEmployeeAndRoleSearchDto) {

    if (Objects.nonNull(employeeRoleWithEmployeeAndRoleSearchDto.getPage())) {
      return responseFactory.getResponse(employeeRoleService.searchWithEmployeeAndRole(employeeRoleWithEmployeeAndRoleSearchDto));
    }
    throw new UserInformException("no page number error");

  }


}
