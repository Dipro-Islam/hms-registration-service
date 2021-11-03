package com.egen.hsms.registration.controller;

import java.math.BigInteger;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.registration.dto.DoctorRoomLogDto;
import com.egen.hsms.registration.service.DoctorRoomLogService;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping(path = "/v1/registration/doctor-log", produces = {"application/json"})
@Slf4j
public class DoctorRoomLogController {
	
	private final DoctorRoomLogService doctorRoomLogService;
	private final ApiResponseEntityFactory responseFactory;
	
	@Autowired
	public DoctorRoomLogController(	DoctorRoomLogService doctorRoomLogService,
	                                   ApiResponseEntityFactory responseFactory) {
		this.doctorRoomLogService = doctorRoomLogService;
		this.responseFactory = responseFactory;
	}
	
	@PostMapping()
	@PreAuthorize("hasRole('ROLE_MANAGE_PATIENT_QUEUE')")
	public ResponseEntity<?> saveDoctorRoomLog(@Valid @RequestBody DoctorRoomLogDto doctorRoomLogDto) {
		try {
			return responseFactory.saveResponse("saved",doctorRoomLogService.save(doctorRoomLogDto));
		} catch (Exception e) {
			log.error("Internal error doctor room entry {}",e.getMessage());
			return responseFactory.errorResponse("Error", e);
		}
	}
	
	@GetMapping()
	@PreAuthorize("hasRole('VIEW_PATIENT_QUEUE_LIST')")
	public ResponseEntity<?> getDoctorRoomLog(@RequestParam BigInteger id) {
		
		try {
			return responseFactory.getResponse(doctorRoomLogService.findById(id));
		} catch (Exception e) {
			log.error("Internal error doctor room view {}",e.getMessage());
			return responseFactory.errorResponse("Error", e);
		}
		
	}
	
	@GetMapping("/search-by-room-id")
	@PreAuthorize("hasRole('VIEW_PATIENT_QUEUE_LIST')")
	public ResponseEntity<?> getDoctorRoomLogByRoomId(@RequestParam Long roomId) {
		
		try {
			return responseFactory.getResponse(doctorRoomLogService.findByRoomId(roomId));
		} catch (Exception e) {
			log.error("Internal error doctor room view {}",e.getMessage());
			return responseFactory.errorResponse("Error", e);
		}
		
	}
}
