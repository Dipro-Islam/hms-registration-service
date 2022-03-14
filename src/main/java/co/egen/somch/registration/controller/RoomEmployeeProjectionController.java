package co.egen.somch.registration.controller;


import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.RoomEmployeeSearchDto;
import co.egen.somch.registration.dto.projection.RoomEmployeeProjection;
import co.egen.somch.registration.service.RoomEmployeeProjectionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/department-room-employee", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
@Tag(name ="RoomEmployeeProjectionController", description="RoomEmployeeProjectionController description")
public class RoomEmployeeProjectionController {

  private final ApiResponseEntityFactory responseFactory;
  private final RoomEmployeeProjectionService derProjectionService;

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<RoomEmployeeProjection>>> getDepartmentRoomEmployeeSearch(
    @RequestBody RoomEmployeeSearchDto derSearchDto) {
    
    return responseFactory.getResponse(derProjectionService.getDepartmentEmployeeRoomSearchPage(derSearchDto));
  
    /*try {
      if(Objects.nonNull(derSearchDto.getPage())) {
        return responseFactory.getResponse(derProjectionService.getDepartmentEmployeeRoomSearchPage(derSearchDto));
      } else {
        return responseFactory.getResponse(derProjectionService.getDepartmentEmployeeRoomSearchList(derSearchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting active room list {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }*/
  }


}
