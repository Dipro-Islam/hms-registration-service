package com.egen.hsms.registration.controller;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.registration.dto.PatientAddedQueueDto;
import com.egen.hsms.registration.dto.PatientAppointmentSearchDto;
import com.egen.hsms.registration.dto.view.AppointedPatientView;
import com.egen.hsms.registration.service.PatientAppointmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;


@RestController
@RequestMapping(path = "/v1/registration/appointment", produces = {"application/json"})
public class PatientAppointmentController {

    private static final Logger logger = LoggerFactory.getLogger(PatientAppointmentController.class);

    private final ApiResponseEntityFactory responseFactory;
    private final PatientAppointmentService patientAppointmentService;

    
    public PatientAppointmentController(ApiResponseEntityFactory responseFactory,
                                        PatientAppointmentService patientAppointmentService) {
        this.responseFactory = responseFactory;
        this.patientAppointmentService = patientAppointmentService;
    }


    @PostMapping("/add-to-queue")
    @PreAuthorize("hasRole('ROLE_MANAGE_PATIENT_QUEUE')")
    public ResponseEntity<Object> addPatientToQueue(@Valid @RequestBody PatientAddedQueueDto queueDto) {

        try {
            logger.info("Adding patient {} to queue ", queueDto.getPatientUid());
            byte[] exportedReport = patientAppointmentService.addPatientToQueue(queueDto);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", queueDto.getPatientUid());
            return ResponseEntity.status(HttpStatus.OK)
                    .headers(headers)
                    .body(exportedReport);
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/queue-room-status")
    @PreAuthorize("hasRole('VIEW_PATIENT_QUEUE_LIST')")
    public ResponseEntity<Object> getPatientQueueRoomStatus() {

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
    @PreAuthorize("hasRole('VIEW_PATIENT_QUEUE_LIST')")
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


    @GetMapping("/opd-print-slip/{appointmentUid}")
    public ResponseEntity<?> printSlip(@PathVariable(name = "appointmentUid") String appointmentUid) {
        try {

            byte[] exportedReport = patientAppointmentService.printOpdDepartmentSerialSlip(appointmentUid);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", appointmentUid);
            return ResponseEntity.status(HttpStatus.OK)
                    .headers(headers)
                    .body(exportedReport);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("errror");

        }
    }


    @GetMapping("/search")
    @PreAuthorize("hasRole('VIEW_PATIENT_QUEUE_LIST')")
    public ResponseEntity<?> searchAppointQueueList(@RequestParam(required = false) String startDate,
                                                    @RequestParam(required = false) String endDate,
                                                    @RequestParam(required = false) String patientUid,
                                                    @RequestParam(required = false) Long departmentId,
                                                    @RequestParam(required = false) String consultation,
                                                    @RequestParam(defaultValue = "0") Integer page,
                                                    @RequestParam(defaultValue = "10") Integer size) {

        try {
            logger.info("startDate: {}, endDate: {}, patientUid: {}, serviceUnitId: {}, consultation: {} ",
                    startDate, endDate, patientUid, departmentId, consultation);

            return responseFactory.getResponse(patientAppointmentService
                    .searchPatientAppointment(startDate, endDate,
                            patientUid, departmentId, consultation, page, size));
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/search/appointed-list")
    @PreAuthorize("hasRole('VIEW_PATIENT_QUEUE_LIST')")
    public ResponseEntity<?> searchAppointedList(@RequestParam(required = false) String startDate,
                                                 @RequestParam(required = false) String endDate,
                                                 @RequestParam(required = false) String patientUid,
                                                 @RequestParam(required = false) Long departmentId,
                                                 @RequestParam(required = false) String phoneNumber,
                                                 @RequestParam(defaultValue = "0") Integer page,
                                                 @RequestParam(defaultValue = "10") Integer size) {

        try {
            logger.info("startDate: {}, endDate: {}, patientUid: {}, departmentId: {}, phoneNumber: {} ",
                    startDate, endDate, patientUid, departmentId, phoneNumber);

            return responseFactory.getResponse(patientAppointmentService
                    .searchAppointedPatientList(startDate, endDate,
                            patientUid, departmentId, phoneNumber, page, size));
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @PostMapping("/search")
    @PreAuthorize("hasRole('VIEW_PATIENT_QUEUE_LIST')")
    public ResponseEntity<?> searchPatientAppointmentList(@RequestBody PatientAppointmentSearchDto appointmentSearchDto) {

        try {
            logger.info("searching patient appointment {} ", appointmentSearchDto);

            return responseFactory.getResponse(patientAppointmentService
                    .searchPatientAppointmentList(appointmentSearchDto));
        } catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }
    
    @GetMapping("/doctor-desk")
    @PreAuthorize("hasRole('MANAGE_DOCTOR_DESK')")
    public ResponseEntity<Object> appointedPatientSummary(){
    	
    	try {
    		return responseFactory.getResponse(patientAppointmentService.findRoomwisePatient());
    	} catch (Exception e) {
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    
    @GetMapping("/search-by-room")
    @PreAuthorize("hasRole('ROLE_VIEW_REGISTRATION')")
    public ResponseEntity<?> searchRegistration(@RequestParam(required = false) Long roomId,
                                                @RequestParam(defaultValue = "0") Integer page,
                                                @RequestParam(defaultValue = "10") Integer size) {
        try {
            logger.info(" {}", roomId);
            List<AppointedPatientView> patientAppointmentList = patientAppointmentService.searchByRoom(roomId, page, size);
            
            return responseFactory.getResponse(patientAppointmentList);
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in patient registration {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
        
    }
}
