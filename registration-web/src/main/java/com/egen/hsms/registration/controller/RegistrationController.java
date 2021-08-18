package com.egen.hsms.registration.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.egen.hsms.registration.entity.Registration;
import com.egen.hsms.registration.service.RegistrationService;


@RestController
@RequestMapping(path = "/v1/registration", produces = {"application/json"})
public class RegistrationController {

    private static final Logger logger = LoggerFactory.getLogger(RegistrationController.class);

    @Autowired
    private RegistrationService registrationService;
    
    @PostMapping("/save-patient")
    ResponseEntity<?> savePatientInformation(@RequestBody Registration registration){
    	try {
    		return ResponseEntity.ok(registrationService.savePatient(registration));
    	} catch (Exception e) {
            logger.info("An error occurred during registration::" + e);
            return null;
        }
    }

}
