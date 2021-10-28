package com.egen.hsms.registration.controller;

import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.registration.dto.DoctorRoomLogDto;
import com.egen.hsms.registration.dto.RegistrationDto;
import com.egen.hsms.registration.service.DoctorRoomLogService;
import com.egen.hsms.registration.service.RegistrationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.math.BigInteger;

@RestController
@RequestMapping(path = "/v1/registration/doctor-log", produces = {"application/json"})
public class DoctorRoomLogController {
	
	private static final Logger logger = LoggerFactory.getLogger(EmergencyRegistrationController.class);
	
	private final DoctorRoomLogService doctorRoomLogService;
	private final ApiResponseEntityFactory responseFactory;
	
	@Autowired
	public DoctorRoomLogController(
		DoctorRoomLogService doctorRoomLogService,
		ApiResponseEntityFactory responseFactory) {
		this.doctorRoomLogService = doctorRoomLogService;
		this.responseFactory = responseFactory;
	}
	
	@PostMapping()
	@PreAuthorize("hasRole('ROLE_MANAGE_PATIENT_QUEUE')")
	public ResponseEntity<?> saveDoctorRoomLog(@Valid @RequestBody DoctorRoomLogDto doctorRoomLogDto) {
		try {
			doctorRoomLogService.save(doctorRoomLogDto);
			return responseFactory.saveResponse("saved");
		} catch (Exception e) {
			e.printStackTrace();
			return responseFactory.errorResponse("Error", e);
		}
	}
	
	@GetMapping()
	@PreAuthorize("hasRole('VIEW_PATIENT_QUEUE_LIST')")
	public ResponseEntity<?> getDoctorRoomLog(@RequestParam BigInteger id) {
		
		try {
			return responseFactory.getResponse(doctorRoomLogService.findById(id));
		} catch (Exception e) {
			e.printStackTrace();
			return responseFactory.errorResponse("Error", e);
		}
		
	}
}
