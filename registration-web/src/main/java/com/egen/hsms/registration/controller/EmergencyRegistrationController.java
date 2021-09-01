package com.egen.hsms.registration.controller;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.registration.dto.RegistrationDto;
import com.egen.hsms.registration.service.RegistrationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/v1/emergency-registration",
        produces = {"application/json"})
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
    public ResponseEntity<?> saveRegistration(@RequestBody RegistrationDto registrationDto) {

        try {
            //@TODO add generic validation to shofiq
            String uid = registrationService.saveRegistration(registrationDto);
            return responseFactory.saveResponse(uid);
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in saving emergency registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }
}
