package co.egen.somch.registration.controller;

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
        try {
            return responseFactory.saveResponse(
              "employee save success", employeeRoleService.save(employeeRoleDto));
        } catch (IllegalArgumentException e) {
            log.error("{}", e.getMessage());
            return responseFactory.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("Error in employee save {}", e.getMessage());
            e.printStackTrace();
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/saveEmployeeWithSystemAdminRole")
    public ResponseEntity<ApiResponse<EmployeeRoleDto>> saveEmployeeWithSystemAdminRole(@Valid @RequestBody EmployeeRoleDto employeeRoleDto) {
        try {
            return responseFactory.saveResponse(
              "employee save success", employeeRoleService.saveEmployeeWithSystemAdminRole(employeeRoleDto));
        } catch (IllegalArgumentException e) {
            log.error("{}", e.getMessage());
            return responseFactory.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("Error in employee save {}", e.getMessage());
            e.printStackTrace();
            return responseFactory.errorResponse("Error");
        }
    }

    @DeleteMapping()
    public ResponseEntity<ApiResponse<EmployeeRoleDto>> delete(@RequestParam String employeeRoleId) {
        try {
            employeeRoleService.delete(employeeRoleId);
            return responseFactory.deleteResponse("employee role removed successfully" );
        } catch (IllegalArgumentException e) {
            log.error("{}", e.getMessage());
            return responseFactory.badRequest(e.getMessage());
        } catch (Exception e) {
            log.error("Error in employee save {}", e.getMessage());
            e.printStackTrace();
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/search/with-employee-and-role")
    public ResponseEntity<ApiResponse<Page<EmployeeRoleDto>>> searchWithEmployeeAndRole(
      @RequestBody EmployeeRoleWithEmployeeAndRoleSearchDto employeeRoleWithEmployeeAndRoleSearchDto) {
        try {
            if(Objects.nonNull(employeeRoleWithEmployeeAndRoleSearchDto.getPage())) {
                return responseFactory.getResponse(employeeRoleService.searchWithEmployeeAndRole(employeeRoleWithEmployeeAndRoleSearchDto));
            }
            return responseFactory.errorResponse("no page number error");
        } catch (Exception e) {
            log.error("Error in getting active Employee list {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }


}
