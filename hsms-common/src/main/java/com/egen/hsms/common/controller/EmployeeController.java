package com.egen.hsms.common.controller;

import javax.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;
import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.dto.PersonDto;
import com.egen.hsms.common.dto.PersonSearchDto;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.PersonService;

@ApiController
public class EmployeeController {
    
    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);
    
    private final PersonService personService;
    private final ApiResponseEntityFactory responseFactory;
    
    @Autowired
    public EmployeeController(PersonService personService,
                              ApiResponseEntityFactory responseFactory) {
        this.personService = personService;
        this.responseFactory = responseFactory;
    }
    
    
    @PostMapping("/setup/employee")
    @PreAuthorize("hasRole('ROLE_MANAGE_EMPLOYEE')")
    public ResponseEntity<?> save(@Valid @RequestBody PersonDto personDto) {
        
        try {
            personService.createPerson(personDto);
            return responseFactory.saveResponse("employee save success");
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in employee save {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @PutMapping("/setup/employee/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_EMPLOYEE')")
    public ResponseEntity<?> update(@PathVariable("id") Long id,
                                    @Valid @RequestBody PersonDto personDto) {
        
        try {
            personService.updatePerson(id, personDto);
            return responseFactory.updateResponse("employee updated success");
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in employee update {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
        
    }
    
    @DeleteMapping("/setup/employee/{id}")
    @PreAuthorize("hasRole('ROLE_MANAGE_EMPLOYEE')")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        
        try {
            personService.changePersonStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in employee delete {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
        
    }
    
    @GetMapping("/setup/employee/{id}")
    @PreAuthorize("hasRole('ROLE_VIEW_EMPLOYEE')")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {
        
        try {
            PersonDto personDto = personService.getPersonById(id);
            return responseFactory.getResponse(personDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in getting employee info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @PostMapping("/setup/employee-search")
    @PreAuthorize("hasRole('ROLE_VIEW_EMPLOYEE')")
    public ResponseEntity<?> getEmployee(@RequestBody PersonSearchDto personSearchDto,
                                         @RequestParam(defaultValue = "0") Integer page,
                                         @RequestParam(defaultValue = "10") Integer size) {
        
        try {
            logger.info("serviceUnitId {} jobTitle {} jobType {} employeeType {} page {} size {}",
                        personSearchDto.getServiceUnitId(), personSearchDto.getJobTitle(),
                        personSearchDto.getJobType(), personSearchDto.getEmployeeType(), page , size);
            
            return responseFactory.getResponse(personService.getAllActiveEmployee(
                personSearchDto.getServiceUnitId(),
                personSearchDto.getJobTitle(),
                personSearchDto.getJobType(),
                personSearchDto.getEmployeeType(),
                page,
                size));
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
        
    }
    
    @PostMapping("/setup/employee-profile-image")
    @PreAuthorize("hasRole('ROLE_VIEW_EMPLOYEE')")
    public ResponseEntity<?> employeeProfileImageSave(
        @RequestPart(value = "file") MultipartFile file) {
        try {
            return responseFactory.getResponse(personService.employeeProfileImageSave(file));
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @PostMapping("/setup/employee-signature")
    @PreAuthorize("hasRole('ROLE_VIEW_EMPLOYEE')")
    public ResponseEntity<?> employeeSignatureSave(
        @RequestPart(value = "file") MultipartFile file) {
        try {
            return responseFactory.getResponse(personService.employeeSignatureSave(file));
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @GetMapping(value ="/setup/employee-profile-image",produces = "application/octet-stream")
    public ResponseEntity<?> employeeProfileImageGet(@RequestParam Long employeeId) {
        try {
            final HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=profile.jpg");
            headers.add(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION);
            byte[] file = this.personService.employeeProfileImageGet(employeeId);
            return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        }catch (RuntimeException re){
            return responseFactory.errorResponse(re.getMessage(), re);
        }
    }
    
    @GetMapping(value ="/setup/employee-signature-image",produces = "application/octet-stream")
    public ResponseEntity<?> employeeSignatureImageGet(@RequestParam Long employeeId) {
        try {
            final HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=profile.jpg");
            headers.add(HttpHeaders.ACCESS_CONTROL_EXPOSE_HEADERS, HttpHeaders.CONTENT_DISPOSITION);
            byte[] file = this.personService.employeeSignatureImageGet(employeeId);
            return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(file);
        }catch (RuntimeException re){
            return responseFactory.errorResponse(re.getMessage(), re);
        }
    }
}
