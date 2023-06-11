package co.egen.somch.registration.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.AppointmentQueueDisplayRoomRequestDto;
import co.egen.somch.registration.controller.request_dto.AppointmentQueueDisplayRoomRequestSearchDto;
import co.egen.somch.registration.dto.projection.AppointmentQueueDisplayRoomProjection;
import co.egen.somch.registration.service.AppointmentQueueDisplayRoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping(path = "/queue-display-room")
@Slf4j
@RequiredArgsConstructor
public class AppointmentQueueDisplayRoomController {

  private final ApiResponseEntityFactory responseFactory;
  private final AppointmentQueueDisplayRoomService appointmentQueueDisplayRoomService;

  @PostMapping()
  public ResponseEntity<ApiResponse<Boolean>> save(
    @Valid @RequestBody AppointmentQueueDisplayRoomRequestDto appointmentQueueDisplayRoomRequestDto) {
    return responseFactory.saveResponse("department save success",
      appointmentQueueDisplayRoomService.saveAppointmentQueueDisplayRoom(appointmentQueueDisplayRoomRequestDto));
  }

  // ###use_pagination
  @PostMapping("/getQueueDisplayWithDepartment")
  public ResponseEntity<ApiResponse<List<AppointmentQueueDisplayRoomProjection>>> getQueueDisplayWithDepartment(
    @RequestBody AppointmentQueueDisplayRoomRequestSearchDto searchDto) {
    return responseFactory.getResponse(appointmentQueueDisplayRoomService.getDisplayRoomWithDepartment(searchDto));

  }

}
