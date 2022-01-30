package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.dto.EmployeeRoomDto;
import co.egen.somch.registration.entity.EmployeeRoom;
import co.egen.somch.registration.service.EmployeeRoomService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/employee-room", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class EmployeeRoomController {

    private final EmployeeRoomService employeeRoomService;
    private final ApiResponseEntityFactory responseFactory;
    //private final AuthorizationServiceProxyImpl authorizationServiceProxyImpl;

    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> save(@Valid @RequestBody EmployeeRoomDto employeeRoomDto) {
        try {
            log.info("Saving user room info with user id [{}] and room id [{}]",
                employeeRoomDto.getEmployee().getId(), employeeRoomDto.getRoom().getId());
            EmployeeRoom employeeRoom = employeeRoomService.save(employeeRoomDto);

            //todo: save room attribute in keyclock
            //authorizationServiceProxyImpl.updateEmployeeRoomAttribute(employeeRoom.getEmployee());
            return responseFactory.saveResponse("Employee room save success", employeeRoom);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (IllegalArgumentException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.badRequest(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in Employee Room {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> update(
        @PathVariable String id,
        @Valid @RequestBody EmployeeRoomDto employeeRoomDto) {
        try {
            log.info("update user room info with user id [{}] and room id [{}]",
                employeeRoomDto.getEmployee().getId(), employeeRoomDto.getRoom().getId());
            EmployeeRoom employeeRoom = employeeRoomService.update(id, employeeRoomDto);

            //todo: update room attribute in keyclock
            //authorizationServiceProxyImpl.updateEmployeeRoomAttribute(employeeRoom.getEmployee());
            return responseFactory.updateResponse("Employee room updated success", employeeRoom);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (IllegalArgumentException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.badRequest(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in Patient Room {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> delete(@PathVariable("id") String id) {
        try {
            log.info("Deleting Employee room with id [%s]", id);
            employeeRoomService.disableEmployeeRoom(id);

            //todo: update room attribute in keyclock
            //authorizationServiceProxyImpl.updateEmployeeRoomAttribute(employeeRoom.getEmployee());
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in employee room delete {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> getById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(employeeRoomService.getEmployeeRoomById(id));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in getting employee room info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @GetMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> getActiveList(@RequestParam(value = "searchTerm", required = false) String searchTerm,
                                           @RequestParam(value = "page", required = false) Integer page,
                                           @RequestParam(value = "size", required = false) Integer size) {
        try {
            if(Objects.nonNull(page)) {
                return responseFactory.getResponse(employeeRoomService.getAllEmployeeRoomPage(searchTerm, page, size));
            } else {
                return responseFactory.getResponse(employeeRoomService.getAllEmployeeRoomList());
            }

        } catch (Exception e) {
            log.error("Error in getting user room list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
}


