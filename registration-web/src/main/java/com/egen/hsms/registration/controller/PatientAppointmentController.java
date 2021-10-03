package com.egen.hsms.registration.controller;

import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.registration.dto.PatientAddedQueueDto;
import com.egen.hsms.registration.dto.RegistrationDto;
import com.egen.hsms.registration.service.PatientAppointmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/v1/registration/patient-appointment", produces = {"application/json"})
public class PatientAppointmentController {

    private static final Logger logger = LoggerFactory.getLogger(PatientAppointmentController.class);

    private final ApiResponseEntityFactory responseFactory;
    private final PatientAppointmentService patientAppointmentService;

    @Autowired
    public PatientAppointmentController(ApiResponseEntityFactory responseFactory,
                                        PatientAppointmentService patientAppointmentService) {
        this.responseFactory = responseFactory;
        this.patientAppointmentService = patientAppointmentService;
    }


    @PostMapping("/add-to-queue")
    public ResponseEntity<?> addPatientToQueue(@Valid @RequestBody PatientAddedQueueDto queueDto) {

        try {
            logger.info("Adding patient {} to queue ", queueDto.getPatientUid());
            patientAppointmentService.addPatientToQueue(queueDto);
            return responseFactory.saveResponse(null);
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/queue-room-status")
    // TODO: need to authorization validation
    public ResponseEntity<?> getPatientQueueRoomStatus() {

        try {
            return responseFactory.getResponse(patientAppointmentService
                    .getPatientQueueRoomStatus());
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in patient queue room status {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/appointed-patient-list")
    // TODO: need to authorization validation
    public ResponseEntity<?> getAllAppointedPatientList(@RequestParam(required = false, defaultValue = "0") Integer page,
                                                        @RequestParam(required = false, defaultValue = "10") Integer size) {

        try {
            return responseFactory.getResponse(patientAppointmentService
                    .getAllAppointedPatientList(page, size));
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in patient queue room status {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }
}
