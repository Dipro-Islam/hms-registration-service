package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.DoctorRoomLogDto;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.service.DoctorRoomLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/doctor-room-log", produces = {"application/json"})
@Slf4j
public class DoctorRoomLogController {

	

}
