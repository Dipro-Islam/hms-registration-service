package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.service.DepartmentService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/api/v1/registration/department", produces = {"application/json"})
@Slf4j
public class DepartmentController {
    private final ApiResponseEntityFactory responseFactory;
    private final DepartmentService departmentService;
    
    @Autowired
    public DepartmentController(ApiResponseEntityFactory responseFactory,
                                DepartmentService departmentService) {
        this.responseFactory = responseFactory;
        this.departmentService = departmentService;
    }
    
    @PostMapping("")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> save(@Valid @RequestBody DepartmentDto departmentDto) {
        try {
            ;
            return responseFactory.saveResponse(
                "department save success",
                departmentService.createNewDepartment(departmentDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(departmentService.getDepartmentById(id));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> update(
        @PathVariable("id") String id,
        @Valid @RequestBody DepartmentDto departmentDto) {
        try {
            return responseFactory.updateResponse("updated successfully",
                                                  departmentService.updateDepartment(id, departmentDto));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> delete(@PathVariable("id") String id) {
        try {
            departmentService.changeDepartmentStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @GetMapping("")
    public ResponseEntity<?> getAllDepartment(
        @RequestParam(required = false) String searchTerm,
        @RequestParam(required = false) Integer page,
        @RequestParam(required = false) Integer size) {
        try {
            if (Objects.nonNull(page)) {
                Page<Department> serviceUnits = departmentService.getDepartmentList(searchTerm, page, size);
                return responseFactory.getResponse(serviceUnits);
            } else {
                List<DepartmentDto> departmentDtoList = departmentService.getAllActiveDepartment();
                return responseFactory.getResponse(departmentDtoList);
            }
        } catch (Exception e) {
            log.error("Error in lookup setup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
}
