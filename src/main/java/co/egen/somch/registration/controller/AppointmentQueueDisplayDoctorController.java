package co.egen.somch.registration.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.AppointmentQueueDisplayDoctorSearchDto;
import co.egen.somch.registration.dto.AppointmentQueueDisplayDoctorDto;
import co.egen.somch.registration.dto.projection.AppointmentQueueDisplayRoomProjection;
import co.egen.somch.registration.service.AppointmentQueueDisplayDoctorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/queue-display-doctor")
@Slf4j
@RequiredArgsConstructor
public class AppointmentQueueDisplayDoctorController {

  private final ApiResponseEntityFactory responseFactory;
  private final AppointmentQueueDisplayDoctorService appointmentQueueDisplayDoctorService;

  @PostMapping()
  public ResponseEntity<ApiResponse<Boolean>> save(
    @RequestBody AppointmentQueueDisplayDoctorDto appointmentQueueDisplayDoctorDto) {
    return responseFactory.saveResponse("save success",
      appointmentQueueDisplayDoctorService.save(appointmentQueueDisplayDoctorDto));
  }

  @PutMapping()
  public ResponseEntity<ApiResponse<Boolean>> update(
     @RequestBody AppointmentQueueDisplayDoctorDto appointmentQueueDisplayDoctorDto) {
    return responseFactory.updateResponse("update success",
      appointmentQueueDisplayDoctorService.update(appointmentQueueDisplayDoctorDto));
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<List<AppointmentQueueDisplayDoctorDto>>> search(
    @RequestBody AppointmentQueueDisplayDoctorSearchDto appointmentQueueDisplayDoctorSearchDto) {
    return responseFactory.getResponse(appointmentQueueDisplayDoctorService.search(appointmentQueueDisplayDoctorSearchDto));
  }

  @PostMapping("/search-v2")
  public ResponseEntity<ApiResponse<List<AppointmentQueueDisplayDoctorDto>>> searchV2(
    @RequestBody AppointmentQueueDisplayDoctorSearchDto appointmentQueueDisplayDoctorSearchDto) {
    return responseFactory.getResponse(appointmentQueueDisplayDoctorService.search(appointmentQueueDisplayDoctorSearchDto));
  }

}
