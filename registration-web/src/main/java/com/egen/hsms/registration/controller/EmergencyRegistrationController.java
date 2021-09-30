package com.egen.hsms.registration.controller;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.registration.dto.RegistrationDto;
import com.egen.hsms.registration.service.RegistrationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/v1/registration/emergency-registration", produces = {"application/json"})
public class EmergencyRegistrationController {

    private static final Logger logger = LoggerFactory.getLogger(EmergencyRegistrationController.class);

    private final RegistrationService registrationService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public EmergencyRegistrationController(RegistrationService registrationService,
                                           ApiResponseEntityFactory responseFactory) {
        this.registrationService = registrationService;
        this.responseFactory = responseFactory;
    }

    @PostMapping()
    @PreAuthorize("hasRole('ROLE_MANAGE_EMERGENCY')")
    public ResponseEntity<?> saveRegistration(@Valid @RequestBody RegistrationDto registrationDto) {

        try {
            String uid = registrationService.saveRegistration(registrationDto);
            return responseFactory.saveResponse(uid);
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in saving emergency registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }
}
