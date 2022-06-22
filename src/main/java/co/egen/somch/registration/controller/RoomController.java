package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.RoomDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.RoomSearchDto;
import co.egen.somch.registration.controller.request_dto.RoomWithDepartmentDto;
import co.egen.somch.registration.service.RoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<RoomWithDepartmentDto>> save(@Valid @RequestBody RoomWithDepartmentDto roomWithDepartmentDto) {
        try {
            return responseFactory.saveResponse("room save success",
                                                roomService.saveRoom(roomWithDepartmentDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in room save {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<RoomWithDepartmentDto>> updateRoom(
        @PathVariable("id") String id,
        @Valid @RequestBody RoomWithDepartmentDto roomWithDepartmentDto) {
        try {
            return responseFactory.updateResponse("Successfully Updated",
                                                  roomService.updateRoom(id, roomWithDepartmentDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in room update {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
        try {
            roomService.disableRoom(id);
            return responseFactory.deleteResponse();
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in room delete {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<RoomDto>> getById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(roomService.getRoomById(id));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting room info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<RoomDto>>> getAllRoom(@RequestBody RoomSearchDto roomSearchDto) {
        try {
            if(Objects.nonNull(roomSearchDto.getPage())) {
                return responseFactory.getResponse(roomService.getAllRoomPage(roomSearchDto));
            } else {
                return responseFactory.getResponse(roomService.getAllRoomList(roomSearchDto));
            }
        } catch (Exception e) {
            log.error("Error in getting active room list {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    @PostMapping("/searchWithDepartment")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<RoomWithDepartmentDto>>> searchWithDepartment(@RequestBody RoomSearchDto roomSearchDto) {
        try {
            if(Objects.nonNull(roomSearchDto.getPage())) {
                return responseFactory.getResponse(roomService.getAllRoomWithDepartmentPage(roomSearchDto));
            } else {
                return responseFactory.getResponse(roomService.getAllRoomWithDepartmentList(roomSearchDto));
            }
        } catch (Exception e) {
            log.error("Error in getting active room list {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    @GetMapping("/department/{departmentId}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<List<RoomDto>>> getRoomListByDepartmentId(@PathVariable String departmentId) {
        try {
            return responseFactory.getResponse(roomService.getAllRoomByDepartmentId(departmentId));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting room info by departmentId {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    @GetMapping("/employee/{employeeId}/employeeType/{employeeType}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<List<RoomDto>>> getRoomListByEmployeeIdAndType(
        @PathVariable String employeeId, @PathVariable String employeeType) {
        try {
            return responseFactory.getResponse(roomService.getRoomListByEmployeeIdAndType(employeeId,employeeType));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting room info by departmentId {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
}
