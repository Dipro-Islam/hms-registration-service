package co.egen.somch.registration.controller;

import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.DoctorRoomLogDto;
import co.egen.somch.registration.service.DoctorRoomLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.math.BigInteger;

@RestController
@RequestMapping(path = "/api/v1/registration/doctor-room-log", produces = {"application/json"})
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
	@PreAuthorize("hasAnyRole('system-admin')")
	public ResponseEntity<?> saveDoctorRoomLog(@Valid @RequestBody DoctorRoomLogDto doctorRoomLogDto) {
		try {
			return responseFactory.saveResponse("saved",doctorRoomLogService.save(doctorRoomLogDto));
		} catch (Exception e) {
			log.error("Internal error doctor room entry {}",e.getMessage());
			return responseFactory.errorResponse("Error", e);
		}
	}
	
	@GetMapping()
	@PreAuthorize("hasAnyRole('system-admin')")
	public ResponseEntity<?> getDoctorRoomLog(@RequestParam String id) {
		try {
			return responseFactory.getResponse(doctorRoomLogService.findById(id));
		} catch (Exception e) {
			log.error("Internal error doctor room view {}",e.getMessage());
			return responseFactory.errorResponse("Error", e);
		}
	}
	
	@GetMapping("/search-by-room-id")
	@PreAuthorize("hasAnyRole('system-admin')")
	public ResponseEntity<?> getDoctorRoomLogByRoomId(@RequestParam String roomId) {
		try {
			return responseFactory.getResponse(doctorRoomLogService.findByRoomId(roomId));
		} catch (Exception e) {
			log.error("Internal error doctor room view {}",e.getMessage());
			return responseFactory.errorResponse("Error", e);
		}
	}
}
