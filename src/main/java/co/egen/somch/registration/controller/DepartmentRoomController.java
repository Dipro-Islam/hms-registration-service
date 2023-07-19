package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.DepartmentRoomDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.DepartmentRoomSearchDto;
import co.egen.somch.registration.dto.projection.DepartmentRoomProjection;
import co.egen.somch.registration.service.DepartmentRoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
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
    log.info("Saving user room info with user id [{}] and room id [{}]",
      departmentRoomDto.getDepartmentDto().getId(), departmentRoomDto.getRoomDto().getId());
    DepartmentRoomDto savedDepartmentRoomDto = departmentRoomService.save(departmentRoomDto);

    return responseFactory.saveResponse("Department room save success", savedDepartmentRoomDto);
  }

  @PostMapping("/search-with-department-room")
  public ResponseEntity<ApiResponse<Page<DepartmentRoomDto>>> searchWithDepartmentRoom(
    @RequestBody DepartmentRoomSearchDto departmentRoomSearchDto) {
    if (Objects.nonNull(departmentRoomSearchDto.getPage())) {
      return responseFactory.getResponse(departmentRoomService.searchWithDepartmentRoom(departmentRoomSearchDto));
    }
    throw new UserInformException("No page");
  }

  // ###use_pagination
  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<DepartmentRoomProjection>>> getAllDepartmentRoom(
    @RequestBody DepartmentRoomSearchDto departmentRoomSearchDto) {
    if (Objects.nonNull(departmentRoomSearchDto.getPage())) {
      return responseFactory.getResponse(departmentRoomService.getAllDepartmentRoomPage(departmentRoomSearchDto));
    } else {
      return responseFactory.getResponse(departmentRoomService.getAllDepartmentRoomList(departmentRoomSearchDto));
    }
  }

  // ###use_pagination
  @GetMapping("/getByCurrentEmployee")
  public ResponseEntity<ApiResponse<List<DepartmentRoomProjection>>> getAllDepartmentRoomByEmployeeId() {
    return responseFactory.getResponse(departmentRoomService.getByCurrentEmployeeId());
  }

  // ###use_pagination
  @GetMapping(value = {"/department"})
  public ResponseEntity<ApiResponse<List<DepartmentRoomProjection>>> getAllByDepartmentId(
    @RequestParam String departmentId) {
    return responseFactory.getResponse(departmentRoomService.getAllByDepartmentId(departmentId));
  }

}


