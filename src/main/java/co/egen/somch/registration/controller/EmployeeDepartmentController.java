package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.EmployeeDepartmentSearchDto;
import co.egen.somch.common.dto.registration_service.EmployeeDepartmentDto;
import co.egen.somch.registration.dto.projection.EmployeeDepartmentProjection;
import co.egen.somch.registration.proxy.authorization_service.AuthorizationServiceProxyImpl;
import co.egen.somch.registration.service.EmployeeDepartmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.security.Principal;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/employee-department", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class EmployeeDepartmentController {

  private final EmployeeDepartmentService employeeDepartmentService;
  private final ApiResponseEntityFactory responseFactory;
  private final AuthorizationServiceProxyImpl authorizationServiceProxyImpl;

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<EmployeeDepartmentDto>> save(@Valid @RequestBody EmployeeDepartmentDto employeeDepartmentDto) {
    try {
//          log.info("Saving employee department info with employee id [{}] and department id [{}]",
//            employeeDepartmentDto.getEmployee().getId(), employeeDepartmentDto.getDepartment().getId());
      return responseFactory.saveResponse(
        "employee department save success",
        employeeDepartmentService.save(employeeDepartmentDto));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (IllegalArgumentException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.badRequest(e.getMessage());
    } catch (DataIntegrityViolationException e) {
      log.error("Unique key ConstraintViolationException error {}", e.getMessage());
      return responseFactory.errorResponse("Save failed. Duplicate value found");
    } catch (Exception e) {
      log.error("Error in Employee department {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<EmployeeDepartmentDto>> update(
    @PathVariable("id") String id,
    @Valid @RequestBody EmployeeDepartmentDto employeeDepartmentDto) {
    try {
      return responseFactory.updateResponse("Successfully Updated",
        employeeDepartmentService.update(id, employeeDepartmentDto));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (IllegalArgumentException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.badRequest(e.getMessage());
    } catch (DataIntegrityViolationException e) {
      log.error("Unique key ConstraintViolationException error {}", e.getMessage());
      return responseFactory.errorResponse("Update failed. Duplicate value found");
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in Employee Department {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
    try {
      employeeDepartmentService.disableEmployeeDepartment(id);
      return responseFactory.deleteResponse("Successfully Deleted");
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in employee department delete {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<EmployeeDepartmentProjection>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(employeeDepartmentService.getEmployeeDepartmentById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in getting employee department info by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }


  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<EmployeeDepartmentProjection>>> getAllEmployeeRoom(
    @RequestBody EmployeeDepartmentSearchDto employeeDepartmentSearchDto) {
    try {
      if (Objects.nonNull(employeeDepartmentSearchDto.getPage())) {
        return responseFactory.getResponse(employeeDepartmentService.getAllEmployeeDepartmentPage(employeeDepartmentSearchDto));
      } else {
        return responseFactory.getResponse(employeeDepartmentService.getAllEmployeeDepartmentList(employeeDepartmentSearchDto));
      }
    } catch (Exception e) {
      log.error("Error in EmployeeDepartment search  {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/getByEmployeeId")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<List<EmployeeDepartmentProjection>>>
  getAllEmployeeDepartmentByEmployeeId(Principal principal) {
    try {

      //todo: need to rewrite the service. value is fixed now. need employee id form security.
      System.out.println(principal.getName());
      String employeeId ="c9cbb788-962e-43b3-b2fd-ed3b9267cf21";
      return responseFactory.getResponse(employeeDepartmentService.getByEmployeeId(employeeId));

    } catch (Exception e) {
      log.error("Error in EmployeeDepartment search  {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

}
