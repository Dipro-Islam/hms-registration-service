package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.service.PatientService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/patient", produces = {"application/json"})
@Slf4j
public class PatientController {
    
    private final PatientService patientService;
    private final ApiResponseEntityFactory responseFactory;
    
    @Autowired
    public PatientController(
        PatientService patientService,
        ApiResponseEntityFactory responseFactory) {
        this.patientService = patientService;
        this.responseFactory = responseFactory;
    }
    
    @GetMapping()
    public ResponseEntity<?> getAll() {
        try {
            return responseFactory.getResponse(patientService.findAll());
        } catch (Exception e) {
            log.error("Error in active user list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        try {
            patientService.removePatient(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in deleting user {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
}
