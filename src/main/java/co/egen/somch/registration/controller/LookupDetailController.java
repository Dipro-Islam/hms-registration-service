package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.DepartmentSearchDto;
import co.egen.somch.registration.controller.request_dto.LookupDetailSearchDto;
import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.dto.LookupDetailDto;
import co.egen.somch.registration.service.LookupDetailService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/lookup-detail", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
public class LookupDetailController {
    
    private final LookupDetailService lookupDetailService;
    private final ApiResponseEntityFactory responseFactory;
    
    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<LookupDetailDto>> save(@Valid @RequestBody LookupDetailDto lookupDetailDto) {
        try {
            return responseFactory.saveResponse(
                "Lookup detail save success",
                lookupDetailService.save(lookupDetailDto));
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
    public ResponseEntity<ApiResponse<LookupDetailDto>> update(
        @PathVariable("id") String id,
        @Valid @RequestBody LookupDetailDto lookupDetailDto) {
        try {
            lookupDetailService.update(id, lookupDetailDto);
            return responseFactory.deleteResponse();
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in LookupDetail {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    @DeleteMapping("/{id}")
        @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
        try {
            lookupDetailService.disable(id);
            return responseFactory.deleteResponse();
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in LookupDetail {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<LookupDetailDto>> getById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(lookupDetailService.getLookupDetailById(id));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in LookupDetail {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    
    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<LookupDetailDto>>> searchLookupDetail(
        @RequestBody LookupDetailSearchDto lookupDetailSearchDto) {
        try {
            if(Objects.nonNull(lookupDetailSearchDto.getPage())) {
                return responseFactory.getResponse(lookupDetailService.searchLookupDetail(lookupDetailSearchDto));
            } else {
                return responseFactory.getResponse(lookupDetailService.getAllLookupDetailPage());
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in searchDepartment {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    
    
}
