package co.egen.somch.registration.controller;


import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.DepartmentEmployeeRoomSearchDto;
import co.egen.somch.registration.dto.projection.DepartmentEmployeeRoomProjection;
import co.egen.somch.registration.service.DepartmentEmployeeRoomProjectionService;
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

import java.util.Objects;

@RestController
@RequestMapping(path = "/department-employee-room", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
@Tag(name ="DepartmentEmployeeRoomProjectionController", description="DepartmentEmployeeRoomProjectionController description")
public class DepartmentEmployeeRoomProjectionController {

  private final ApiResponseEntityFactory responseFactory;
  private final DepartmentEmployeeRoomProjectionService derProjectionService;

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<DepartmentEmployeeRoomProjection>>> getDepartmentEmployeeRoomSearch(
    @RequestBody DepartmentEmployeeRoomSearchDto derSearchDto) {
    try {
      if(Objects.nonNull(derSearchDto.getPage())) {
        return responseFactory.getResponse(derProjectionService.getDepartmentEmployeeRoomSearchPage(derSearchDto));
      } else {
        return responseFactory.getResponse(derProjectionService.getDepartmentEmployeeRoomSearchList(derSearchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting active room list {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }


}
