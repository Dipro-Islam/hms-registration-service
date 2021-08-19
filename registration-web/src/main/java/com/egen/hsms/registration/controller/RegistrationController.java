package com.egen.hsms.registration.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.registration.entity.Registration;
import com.egen.hsms.registration.service.RegistrationService;


@RestController
@RequestMapping(path = "/v1/registration", produces = {"application/json"})
public class RegistrationController {

    private static final Logger logger = LoggerFactory.getLogger(RegistrationController.class);

    private final RegistrationService registrationService;
    
    private final ApiResponseEntityFactory responseFactory;
    
    @Autowired
    public RegistrationController(
    				RegistrationService registrationService,
    				ApiResponseEntityFactory responseFactory
    				) {
			this.registrationService = registrationService;
			this.responseFactory = responseFactory;  	
    }
    
    
    @PostMapping("/save-patient")
    ResponseEntity<?> savePatientInformation(@RequestBody Registration registration){
    	try {
	    	registrationService.savePatient(registration);
	    	return responseFactory.saveResponse("Registration save success");
    	}catch (Exception e) {
    		logger.error("Error in patient registration {}",e.getMessage());
    		return responseFactory.errorResponse("Error", e);
    	}
    	
    }

}
