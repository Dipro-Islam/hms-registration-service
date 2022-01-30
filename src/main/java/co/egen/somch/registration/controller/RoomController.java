package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.RoomDto;
import co.egen.somch.registration.service.RoomService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/room", produces = {"application/json"})
@Slf4j
public class RoomController {
    
    private final RoomService roomService;
    private final ApiResponseEntityFactory responseFactory;
    
    @Autowired
    public RoomController(RoomService roomService,
                          ApiResponseEntityFactory responseFactory) {
        this.roomService = roomService;
        this.responseFactory = responseFactory;
    }
    
    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> save(@Valid @RequestBody RoomDto roomDto) {
        try {
            return responseFactory.saveResponse("room save success", roomService.saveRoom(roomDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in room save {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> updateRoom(
        @PathVariable("id") String id,
        @Valid @RequestBody RoomDto roomDto) {
        try {
            return responseFactory.updateResponse("Successfully Updated",
                roomService.updateRoom(id, roomDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in room update {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> delete(@PathVariable("id") String id) {
        try {
            roomService.disableRoom(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in room delete {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> getById(@PathVariable("id") String id) {
        try {
            log.info("getById {}", id);
            return responseFactory.getResponse(roomService.getRoomById(id));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting room info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @GetMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> getAllRoom(@RequestParam(required = false) String searchTerm,
                                      @RequestParam(required = false) Integer page,
                                      @RequestParam(required = false) Integer size) {
        try {
            if(Objects.nonNull(page)) {
                return responseFactory.getResponse(roomService.getAllRoomPage(searchTerm, page, size));
            } else {
                return responseFactory.getResponse(roomService.getAllRoomList());
            }
        } catch (Exception e) {
            log.error("Error in getting active room list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
/*    @GetMapping("/department/{departmentId}")
    public ResponseEntity<?> getRoomListByDepartmentId(@PathVariable String departmentId) {
        try {
            return responseFactory.getResponse(roomService.getAllRoomByDepartmentId(departmentId));
        } catch (Exception e) {
            log.error("Error in getting active room list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }*/
}
