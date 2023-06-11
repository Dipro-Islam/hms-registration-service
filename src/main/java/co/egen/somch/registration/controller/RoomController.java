package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.DepartmentRoomDto;
import co.egen.somch.common.dto.registration_service.RoomDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.RoomSearchDto;
import co.egen.somch.registration.controller.request_dto.RoomWithDepartmentDto;
import co.egen.somch.registration.service.RoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/room", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class RoomController {

  private final RoomService roomService;
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping()
  public ResponseEntity<ApiResponse<RoomWithDepartmentDto>> save(
    @Valid @RequestBody RoomWithDepartmentDto roomWithDepartmentDto) {
    return responseFactory.saveResponse(
      "room save success", roomService.saveRoom(roomWithDepartmentDto));
  }

  @PutMapping()
  public ResponseEntity<ApiResponse<RoomWithDepartmentDto>> updateRoom(
    @RequestParam("id") String id,
    @Valid @RequestBody RoomWithDepartmentDto roomWithDepartmentDto) {
    return responseFactory.updateResponse("Successfully Updated",
      roomService.updateRoom(id, roomWithDepartmentDto));
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<Object>> delete(@RequestParam("id") String id) {
      roomService.disableRoom(id);
      return responseFactory.deleteResponse();
  }

  @GetMapping()
  public ResponseEntity<ApiResponse<RoomDto>> getById(@RequestParam("id") String id) {
    return responseFactory.getResponse(roomService.getRoomById(id));

  }
  // ###use_pagination
  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<RoomDto>>> getAllRoom(@RequestBody RoomSearchDto roomSearchDto) {
    if (Objects.nonNull(roomSearchDto.getPage())) {
      return responseFactory.getResponse(roomService.getAllRoomPage(roomSearchDto));
    } else {
      return responseFactory.getResponse(roomService.getAllRoomList(roomSearchDto));
    }

  }

  @PostMapping("/searchWithDepartment")
  public ResponseEntity<ApiResponse<Page<DepartmentRoomDto>>> searchWithDepartment(
    @RequestBody RoomSearchDto roomSearchDto) {
    if (Objects.nonNull(roomSearchDto.getPage())) {
      return responseFactory.getResponse(roomService.getDepartmentRoomDtoPage(roomSearchDto));
    }
    throw new UserInformException("No page number");

  }
  // ###use_pagination
  @GetMapping("/department")
  public ResponseEntity<ApiResponse<List<RoomDto>>> getRoomListByDepartmentId(@RequestParam String departmentId) {
    return responseFactory.getResponse(roomService.getAllRoomByDepartmentId(departmentId));

  }


}
