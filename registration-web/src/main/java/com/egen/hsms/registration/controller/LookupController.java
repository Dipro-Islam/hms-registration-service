package com.egen.hsms.registration.controller;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.registration.entity.Lookup;
import com.egen.hsms.registration.service.LookupService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/v1/lookup", produces = {"application/json"})
public class LookupController {

    private static final Logger logger = LoggerFactory.getLogger(LookupController.class);

    private final LookupService lookupService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public LookupController(LookupService lookupService,
                            ApiResponseEntityFactory responseFactory) {
        this.lookupService = lookupService;
        this.responseFactory = responseFactory;
    }

    @PostMapping()
    public ResponseEntity<?> saveLookup(@RequestBody Lookup lookup) {
        try {
            logger.info("", lookup);
            lookupService.saveLookup(lookup);
            return responseFactory.saveResponse("lookup save success");
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping("/{id}/id")
    public ResponseEntity<?> getLookupById(@PathVariable("id") Long id) {

        try {
            Lookup lookup = lookupService.getLookupById(id);
            return responseFactory.getResponse(lookup);
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @PutMapping("/{id}/id")
    public ResponseEntity<?> updateLookup(@PathVariable("id") Long id,
                                          @RequestBody Lookup lookup) {

        try {
            lookupService.updateLookup(id, lookup);
            return responseFactory.getResponse(lookup);
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

}
