package com.egen.hsms.registration.controller;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.registration.dto.PatientTicketCounterDto;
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
@RequestMapping(path = "/v1/patient-ticket-counter", produces = {"application/json"})
public class PatientTicketCounterController {


    private static final Logger logger = LoggerFactory.getLogger(PatientTicketCounterController.class);

    private final RegistrationService registrationService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public PatientTicketCounterController(RegistrationService registrationService,
                                          ApiResponseEntityFactory responseFactory) {
        this.registrationService = registrationService;
        this.responseFactory = responseFactory;
    }

    @PostMapping()
    public ResponseEntity<?> savePatientRegistration(@RequestBody PatientTicketCounterDto patientTicketCounterDto) {

        try {
            //@TODO add generic validation to shofiq
            String uid = registrationService.savePatientTicketCounter(patientTicketCounterDto);
            return responseFactory.saveResponse(uid);
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


}
