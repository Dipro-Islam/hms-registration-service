package co.egen.somch.registration.controller;


import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.response_dto.QueueDisplayRoomDepartmentResponse;
import co.egen.somch.registration.dto.QueueDisplayRoomDto;
import co.egen.somch.registration.service.QueueDisplayRoomService;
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
public class QueueDisplayRoomController {
  private final ApiResponseEntityFactory responseFactory;
  private final QueueDisplayRoomService queueDisplayRoomService;

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<List<QueueDisplayRoomDepartmentResponse>>> save(@Valid @RequestBody QueueDisplayRoomDto queueDisplayRoomDto) {
    try {
      return responseFactory.saveResponse("queue display room save success",
          queueDisplayRoomService.saveQueueDisplayRoom(queueDisplayRoomDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in queue display room save {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/getQueueDisplayWithDepartment")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<List<QueueDisplayRoomDto>>> getQueueDisplayWithDepartment() {
    try {
      return responseFactory.getResponse(queueDisplayRoomService.getDisplayRoomWithDepartment());
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }


}
