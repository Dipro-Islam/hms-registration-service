package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.LookupDetailDto;
import co.egen.somch.registration.service.LookupDetailService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/api/v1/registration/lookup-detail", produces = {"application/json"})
@Slf4j
public class LookupDetailController {
    
    private final LookupDetailService lookupDetailService;
    private final ApiResponseEntityFactory responseFactory;
    
    @Autowired
    public LookupDetailController(
        LookupDetailService lookupDetailService,
        ApiResponseEntityFactory responseFactory) {
        this.lookupDetailService = lookupDetailService;
        this.responseFactory = responseFactory;
    }
    
    @PostMapping("/uids")
    public ResponseEntity<?> getListByLookupUidList(@RequestBody String uid) {
        try {
            return responseFactory.getResponse(lookupDetailService.getLookupDetailByUid(uid));
        } catch (Exception e) {
            log.error("Error in LookupDetail {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @PostMapping("")
    @PreAuthorize("hasAnyRole('MANAGE_LOOKUP')")
    public ResponseEntity<?> save(@Valid @RequestBody LookupDetailDto lookupDetailDto) {
        try {
            lookupDetailService.saveLookupDetail(lookupDetailDto);
            return responseFactory.saveResponse("lookup list save success");
        } catch (Exception e) {
            log.error("Error in LookupDetail {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('MANAGE_LOOKUP')")
    public ResponseEntity<?> update(
        @PathVariable("id") String id,
        @Valid @RequestBody LookupDetailDto lookupDetailDto) {
        try {
            lookupDetailService.updateLookupDetail(id, lookupDetailDto);
            return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in LookupDetail {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('MANAGE_LOOKUP')")
    public ResponseEntity<?> delete(@PathVariable("id") String id) {
        try {
            lookupDetailService.deleteLookupDetail(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in LookupDetail {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(lookupDetailService.getLookupDetailById(id));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in LookupDetail {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @GetMapping("/setup/lookupDetail")
    public ResponseEntity<?> getLookupList(
        @RequestParam(required = false) String searchTerm,
        @RequestParam(required = false) Integer page,
        @RequestParam(required = false) Integer size) {
        try {
            if(Objects.nonNull(page)) {
                return responseFactory.getResponse(lookupDetailService.getLookupDetailPage(searchTerm, page, size));
            } else {
                return responseFactory.getResponse(lookupDetailService.getLookupDetailList());
            }
        } catch (Exception e) {
            log.error("Error in LookupDetail {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @GetMapping("/parent/{parentId}")
    public ResponseEntity<?> getListByParentId(@PathVariable("parentId") Long parentId) {
        try {
            return responseFactory.getResponse(lookupDetailService.getLookupListByParentId(parentId));
        } catch (Exception e) {
            log.error("Error in LookupDetail {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
}
