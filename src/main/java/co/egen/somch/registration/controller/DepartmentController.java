package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.DepatmentSearchDto;
import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.service.DepartmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping(path = "/department", produces = {"application/json"})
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

    @GetMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<List<DepartmentDto>>> getAllDepartment() {
        try {
            return responseFactory.getResponse(departmentService.getAllDepartmentList());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in lookup setup {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }


    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<DepartmentDto>>> searchDepartment(@RequestBody DepatmentSearchDto depatmentSearchDto) {
        try {
            return responseFactory.getResponse(departmentService.searchDepartment(depatmentSearchDto));
        } catch (Exception e) {
            log.error("Error in searchDepartment {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
}
