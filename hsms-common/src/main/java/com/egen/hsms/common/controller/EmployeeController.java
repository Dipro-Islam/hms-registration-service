package com.egen.hsms.common.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.dto.PersonDto;
import com.egen.hsms.common.dto.PersonSearchDto;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.PersonService;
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
            logger.info("serviceUnitId {} jobTitle {} jobType {} employeeType {}",
                        personSearchDto.getServiceUnitId(), personSearchDto.getJobTitle(),
                        personSearchDto.getJobType(), personSearchDto.getEmployeeType());
            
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
}
