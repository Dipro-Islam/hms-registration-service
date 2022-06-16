package co.egen.somch.registration.controller;


import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.AppointmentQueueDisplayRoomRequestDto;
import co.egen.somch.registration.controller.request_dto.AppointmentQueueDisplayRoomRequestSearchDto;
import co.egen.somch.registration.dto.projection.AppointmentQueueDisplayRoomProjection;
import co.egen.somch.registration.service.AppointmentQueueDisplayRoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping(path = "/queue-display-room", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class AppointmentQueueDisplayRoomController {
  private final ApiResponseEntityFactory responseFactory;
  private final AppointmentQueueDisplayRoomService appointmentQueueDisplayRoomService;

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Boolean>> save(@Valid @RequestBody AppointmentQueueDisplayRoomRequestDto appointmentQueueDisplayRoomRequestDto) {
    try {
      return responseFactory.saveResponse(
          "department save success",
          appointmentQueueDisplayRoomService.saveAppointmentQueueDisplayRoom(appointmentQueueDisplayRoomRequestDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in department {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/getQueueDisplayWithDepartment")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<List<AppointmentQueueDisplayRoomProjection>>> getQueueDisplayWithDepartment(
      @RequestBody AppointmentQueueDisplayRoomRequestSearchDto searchDto) {
    try {
      return responseFactory.getResponse(appointmentQueueDisplayRoomService.getDisplayRoomWithDepartment(searchDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }


}
