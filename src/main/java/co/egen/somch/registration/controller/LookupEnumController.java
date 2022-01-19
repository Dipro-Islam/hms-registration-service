package co.egen.somch.registration.controller;

import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.service.LookupEnumService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v1/registration/lookup-enum", produces = {"application/json"})
@Slf4j
public class LookupEnumController {
    
    private final LookupEnumService lookupEnumService;
    private final ApiResponseEntityFactory responseFactory;
    
    @Autowired
    public LookupEnumController(
        LookupEnumService lookupEnumService,
        ApiResponseEntityFactory responseFactory) {
        this.lookupEnumService = lookupEnumService;
        this.responseFactory = responseFactory;
    }
    
    @GetMapping()
    public ResponseEntity<?> getAllActive() {
        try {
            return responseFactory.getResponse(lookupEnumService.getAllLookupEnum());
        } catch (Exception e) {
            log.error("Error in lookup enum {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
}
