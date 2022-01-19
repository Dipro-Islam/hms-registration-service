package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.EmployeeDto;
import co.egen.somch.registration.dto.PersonSearchDto;
import co.egen.somch.registration.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/api/v1/registration/employee", produces = {"application/json"})
@Slf4j
public class EmployeeController {

    private final EmployeeService employeeService;
    private final ApiResponseEntityFactory responseFactory;
    
    @Autowired
    public EmployeeController(
        EmployeeService employeeService,
        ApiResponseEntityFactory responseFactory) {
        this.employeeService = employeeService;
        this.responseFactory = responseFactory;
    }
    
    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> save(@Valid @RequestBody EmployeeDto employeeDto) {
        try {
            employeeService.saveEmployee(employeeDto);
            return responseFactory.saveResponse("employee save success");
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in employee save {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> update(@PathVariable("id") String id,
                                    @Valid @RequestBody EmployeeDto employeeDto) {
        try {
            employeeService.updatePerson(id, employeeDto);
            return responseFactory.updateResponse("employee updated success");
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in employee update {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> delete(@PathVariable("id") String id) {
        try {
            employeeService.changePersonStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in employee delete {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> getById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(employeeService.getPersonById(id));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting employee info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> getEmployee(@RequestBody PersonSearchDto personSearchDto,
                                         @RequestParam(defaultValue = "0") Integer page,
                                         @RequestParam(defaultValue = "10") Integer size) {
        try {
            log.info("serviceUnitId {} jobTitle {} jobType {} employeeType {} page {} size {}",
                        personSearchDto.getServiceUnitId(), personSearchDto.getJobTitle(),
                        personSearchDto.getJobType(), personSearchDto.getEmployeeType(), page , size);
            return responseFactory.getResponse(employeeService.getAllActiveEmployee(
                personSearchDto.getServiceUnitId(),
                personSearchDto.getJobTitle(),
                personSearchDto.getJobType(),
                personSearchDto.getEmployeeType(),
                page,
                size));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    /*@PostMapping("/setup/employee-profile-image")
    @PreAuthorize("hasRole('ROLE_VIEW_EMPLOYEE')")
    public ResponseEntity<?> employeeProfileImageSave(
        @RequestPart(value = "file") MultipartFile file) {
        try {
            return responseFactory.getResponse(employeeService.employeeProfileImageSave(file));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }*/
    
    /*@PostMapping("/setup/employee-signature")
    @PreAuthorize("hasRole('ROLE_VIEW_EMPLOYEE')")
    public ResponseEntity<?> employeeSignatureSave(
        @RequestPart(value = "file") MultipartFile file) {
        try {
            return responseFactory.getResponse(employeeService.employeeSignatureSave(file));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }*/
    
   /* @GetMapping(value ="/setup/employee-profile-image",produces = "application/octet-stream")
    public ResponseEntity<?> employeeProfileImageGet(@RequestParam String employeeId) {
        try {
            final HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=profile.jpg");
            headers.add(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION);
            byte[] file = this.employeeService.employeeProfileImageGet(employeeId);
            return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        }catch (RuntimeException re){
            return responseFactory.errorResponse(re.getMessage(), re);
        }
    }*/
    
    /*@GetMapping(value ="/setup/employee-signature-image",produces = "application/octet-stream")
    public ResponseEntity<?> employeeSignatureImageGet(@RequestParam String employeeId) {
        try {
            final HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=profile.jpg");
            headers.add(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION);
            byte[] file = this.employeeService.employeeSignatureImageGet(employeeId);
            return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        }catch (RuntimeException re){
            return responseFactory.errorResponse(re.getMessage(), re);
        }
    }*/
}
