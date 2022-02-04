package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.DepartmentSearchDto;
import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.service.DepartmentService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/department", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
public class DepartmentController {
    
    private final ApiResponseEntityFactory responseFactory;
    private final DepartmentService departmentService;
    
    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<DepartmentDto>> save(@Valid @RequestBody DepartmentDto departmentDto) {
        try {
            return responseFactory.saveResponse(
                "department save success",
                departmentService.saveDepartment(departmentDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<DepartmentDto>> update(
        @PathVariable("id") String id,
        @Valid @RequestBody DepartmentDto departmentDto) {
        try {
            return responseFactory.updateResponse("updated successfully",
                                                  departmentService.updateDepartment(id, departmentDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
        try {
            departmentService.disableDepartment(id);
            return responseFactory.deleteResponse();
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<DepartmentDto>> getById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(departmentService.getDepartmentById(id));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<DepartmentDto>>> searchDepartment(
        @RequestBody DepartmentSearchDto departmentSearchDto) {
        try {
            if(departmentSearchDto.getPage() >= 0 && departmentSearchDto.getSize() >= 1) {
                return responseFactory.getResponse(departmentService.searchDepartment(departmentSearchDto));
            } else {
                return responseFactory.getResponse(departmentService.getAllDepartmentPage(departmentSearchDto));
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in searchDepartment {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
}
