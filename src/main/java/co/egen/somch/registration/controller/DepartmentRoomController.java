package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.DepartmentRoomDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.DepartmentRoomSearchDto;
import co.egen.somch.registration.dto.projection.DepartmentRoomProjection;
import co.egen.somch.registration.dto.projection.EmployeeRoomProjection;
import co.egen.somch.registration.service.DepartmentRoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.security.Principal;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/department-room")
@Slf4j
@RequiredArgsConstructor
public class DepartmentRoomController {

  private final DepartmentRoomService departmentRoomService;
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping()
  public ResponseEntity<ApiResponse<DepartmentRoomDto>> save(@Valid @RequestBody DepartmentRoomDto departmentRoomDto) {
    try {
      log.info("Saving user room info with user id [{}] and room id [{}]",
          departmentRoomDto.getDepartment().getId(), departmentRoomDto.getRoom().getId());
      DepartmentRoomDto savedDepartmentRoomDto = departmentRoomService.save(departmentRoomDto);

      return responseFactory.saveResponse("Department room save success", savedDepartmentRoomDto);
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (IllegalArgumentException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.badRequest(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in Department Room {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<DepartmentRoomProjection>>> getAllDepartmentRoom(
    @RequestBody DepartmentRoomSearchDto departmentRoomSearchDto) {
    try {
      if(Objects.nonNull(departmentRoomSearchDto.getPage())) {
        return responseFactory.getResponse(departmentRoomService.getAllDepartmentRoomPage(departmentRoomSearchDto));
      } else {
        return responseFactory.getResponse(departmentRoomService.getAllDepartmentRoomList(departmentRoomSearchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting user room list {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }


  @GetMapping("/getByCurrentEmployee")
  public ResponseEntity<ApiResponse<List<DepartmentRoomProjection>>>
  getAllDepartmentRoomByEmployeeId() {
    try {
      return responseFactory.getResponse(departmentRoomService.getByCurrentEmployeeId());
    } catch (Exception e) {
      log.error("Error in EmployeeDepartment search  {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping(value = {"/department"})
  public ResponseEntity<ApiResponse<List<DepartmentRoomProjection>>> getAllByDepartmentId(
    @RequestParam String departmentId) {
    try {
      return responseFactory.getResponse(
        departmentRoomService.getAllByDepartmentId(departmentId)
      );
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in getting employee room info by departmentId {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

}


