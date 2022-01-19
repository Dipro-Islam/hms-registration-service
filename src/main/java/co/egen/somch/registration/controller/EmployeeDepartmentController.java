package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.EmployeeDepartmentDto;
import co.egen.somch.registration.entity.EmployeeDepartment;
import co.egen.somch.registration.proxy.AuthorizationServiceProxyImpl;
import co.egen.somch.registration.service.EmployeeDepartmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/api/v1/registration/employee-department", produces = {"application/json"})
@Slf4j
public class EmployeeDepartmentController {
    
    private final EmployeeDepartmentService employeeDepartmentService;
    private final AuthorizationServiceProxyImpl authorizationServiceProxyImpl;
    private final ApiResponseEntityFactory responseFactory;
    
    @Autowired
    public EmployeeDepartmentController(
        EmployeeDepartmentService employeeDepartmentService,
        AuthorizationServiceProxyImpl authorizationServiceProxyImpl,
        ApiResponseEntityFactory responseFactory) {
        this.employeeDepartmentService = employeeDepartmentService;
        this.authorizationServiceProxyImpl = authorizationServiceProxyImpl;
        this.responseFactory = responseFactory;
    }
    
    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> save(@Valid @RequestBody EmployeeDepartmentDto employeeDepartmentDto) {
        try {
            EmployeeDepartment employeeDepartment = employeeDepartmentService.saveEmployeeDepartment(employeeDepartmentDto);
            return responseFactory.saveResponse("room save success");
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in grant service unit {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> update(
        @PathVariable("id") String id,
        @Valid @RequestBody EmployeeDepartmentDto employeeDepartmentDto) {
        try {
            employeeDepartmentService.updateEmployeeDepartment(id, employeeDepartmentDto);
            return responseFactory.updateResponse("Successfully Updated");
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in grant service unit update {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> delete(@PathVariable("id") String id) {
        try {
            employeeDepartmentService.updateEmployeeDepartment(id);
            return responseFactory.deleteResponse("Successfully Deleted");
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in grant service unit delete {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(employeeDepartmentService.getEmployeeDepartmentById(id));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in grant service unit by id {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @GetMapping()
    public ResponseEntity<?> getActiveList(@RequestParam(required = false) String searchTerm,
                                           @RequestParam(required = false) Integer page,
                                           @RequestParam(required = false) Integer size) {
        try {
            if (Objects.nonNull(page)) {
                return responseFactory.getResponse(
                    employeeDepartmentService.getAllEmployeeDepartment(searchTerm, page, size));
            } else {
                return responseFactory.getResponse(employeeDepartmentService.getAllEmployeeDepartment());
            }
            
        } catch (Exception e) {
            log.error("Error in getting active grant service unit list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    /*@GetMapping("/grant-service-unit/user/{userId}")
    public ResponseEntity<?> getUserGrantedServiceUnitList(@PathVariable Long userId) {
        try {
            List<GrantServiceUnitDto> grantServiceUnitDtoList = employeeDepartmentService
                .getAllServiceUnitByUserId(userId);
            return responseFactory.getResponse(grantServiceUnitDtoList);
        } catch (Exception e) {
            log.error("Error in getting user grant service unit list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }*/
}
