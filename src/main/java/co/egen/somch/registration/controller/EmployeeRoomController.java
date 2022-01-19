package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.EmployeeRoomDto;
import co.egen.somch.registration.entity.EmployeeRoom;
import co.egen.somch.registration.proxy.AuthorizationServiceProxyImpl;
import co.egen.somch.registration.service.EmployeeRoomService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/api/v1/registration/employee-room", produces = {"application/json"})
@Slf4j
public class EmployeeRoomController {
    
    private final EmployeeRoomService employeeRoomService;
    private final ApiResponseEntityFactory responseFactory;
    private final AuthorizationServiceProxyImpl authorizationServiceProxyImpl;
    
    @Autowired
    public EmployeeRoomController(
        EmployeeRoomService employeeRoomService,
        AuthorizationServiceProxyImpl authorizationServiceProxyImpl,
        ApiResponseEntityFactory responseFactory) {
        this.employeeRoomService = employeeRoomService;
        this.authorizationServiceProxyImpl = authorizationServiceProxyImpl;
        this.responseFactory = responseFactory;
    }
    
    
    @PostMapping("/user-room")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> save(@Valid @RequestBody EmployeeRoomDto employeeRoomDto) {
        try {
            log.info("Saving user room info with user id [{}] and room id [{}]",
                        employeeRoomDto.getUserId(), employeeRoomDto.getRoomId());
            EmployeeRoom employeeRoom = employeeRoomService.create(employeeRoomDto);
            authorizationServiceProxyImpl.updateEmployeeRoomAttribute(employeeRoom.getEmployee());
            return responseFactory.saveResponse("user room save success");
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (IllegalArgumentException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.badRequest(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in User Room {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @GetMapping("/user-room/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(employeeRoomService.getUserRoomById(id));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in getting user room info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @PutMapping("/user-room/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> update(
        @PathVariable String id,
        @Valid @RequestBody EmployeeRoomDto employeeRoomDto) {
        try {
            log.info("update user room info with user id [{}] and room id [{}]",
                     employeeRoomDto.getUserId(), employeeRoomDto.getRoomId());
            EmployeeRoom employeeRoom = employeeRoomService.update(id, employeeRoomDto);
            authorizationServiceProxyImpl.updateEmployeeRoomAttribute(employeeRoom.getEmployee());
            return responseFactory.updateResponse("user room updated success");
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (IllegalArgumentException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.badRequest(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in User Room {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @GetMapping("/user-room/state-change")
    public ResponseEntity<?> roomStateChange(
        @RequestParam String roomId,
        @RequestParam Integer state) {
        try {
            return responseFactory.updateResponse("user room updated success",
                                                  employeeRoomService.roomStateChange(roomId, state));
        } catch (RuntimeException e) {
            e.printStackTrace();
            log.error("Error in User Room {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @GetMapping("/user-room-by-room-id")
    public ResponseEntity<?> getUserRoomByRoomId(@RequestParam String roomId) {
        try {
            return responseFactory.getResponse(employeeRoomService.getUserRoomByRoomId(roomId));
        } catch (Exception e) {
            log.error("Error in getting user room list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    
    @DeleteMapping("/user-room/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> delete(@PathVariable("id") String id) {
        try {
            log.info("Deleting user room with id [%s]", id);
            EmployeeRoom employeeRoom = employeeRoomService.delete(id);
            authorizationServiceProxyImpl.updateEmployeeRoomAttribute(employeeRoom.getEmployee());
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in user room delete {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    
    @GetMapping("/user-room-list")
    public ResponseEntity<?> getActiveList(@RequestParam(value = "searchTerm", required = false) String searchTerm,
                                           @RequestParam(value = "page", required = false) Integer page,
                                           @RequestParam(value = "size", required = false) Integer size) {
        try {
            log.info("****** Getting user room list ******");
            return responseFactory.getResponse(employeeRoomService.getAllUserRoom(searchTerm, page, size));
        } catch (Exception e) {
            log.error("Error in getting user room list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
}


