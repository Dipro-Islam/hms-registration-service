package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.EmployeeRoomSearchDto;
import co.egen.somch.registration.dto.EmployeeRoomDto;
import co.egen.somch.registration.dto.projection.DepartmentRoomProjection;
import co.egen.somch.registration.dto.projection.EmployeeRoomProjection;
import co.egen.somch.registration.service.EmployeeRoomService;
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
@RequestMapping(path = "/employee-room", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class EmployeeRoomController {

    private final EmployeeRoomService employeeRoomService;
    private final ApiResponseEntityFactory responseFactory;
    //private final AuthorizationServiceProxyImpl authorizationServiceProxyImpl;

    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<EmployeeRoomDto>> save(@Valid @RequestBody EmployeeRoomDto employeeRoomDto) {
        try {
            log.info("Saving user room info with user id [{}] and room id [{}]",
                employeeRoomDto.getEmployee().getId(), employeeRoomDto.getRoom().getId());
            EmployeeRoomDto savedEmployeeRoomDto = employeeRoomService.save(employeeRoomDto);

            //todo: save room attribute in keyclock
            //authorizationServiceProxyImpl.updateEmployeeRoomAttribute(employeeRoom.getEmployee());
            return responseFactory.saveResponse("Employee room save success", savedEmployeeRoomDto);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (IllegalArgumentException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.badRequest(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in Employee Room {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<EmployeeRoomDto>> update(
        @PathVariable String id,
        @Valid @RequestBody EmployeeRoomDto employeeRoomDto) {
        try {
//            log.info("update user room info with user id [{}] and room id [{}]",
//                employeeRoomDto.getEmployee().getId(), employeeRoomDto.getRoom().getId());
            EmployeeRoomDto savedEmployeeRoomDto = employeeRoomService.update(id, employeeRoomDto);

            //todo: update room attribute in keyclock
            //authorizationServiceProxyImpl.updateEmployeeRoomAttribute(employeeRoom.getEmployee());
            return responseFactory.updateResponse("Employee room updated success", savedEmployeeRoomDto);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (IllegalArgumentException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.badRequest(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in PatientAccount Room {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
        try {
            log.info("Deleting Employee room with id [%s]", id);
            employeeRoomService.disableEmployeeRoom(id);

            //todo: update room attribute in keyclock
            //authorizationServiceProxyImpl.updateEmployeeRoomAttribute(employeeRoom.getEmployee());
            return responseFactory.deleteResponse("Successfully Deleted");
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in employee room delete {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<EmployeeRoomProjection>> getById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(employeeRoomService.getEmployeeRoomById(id));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in getting employee room info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<EmployeeRoomProjection>>> getAllEmployeeRoom(@RequestBody EmployeeRoomSearchDto employeeRoomSearchDto) {
        try {
            if(Objects.nonNull(employeeRoomSearchDto.getPage())) {
                return responseFactory.getResponse(employeeRoomService.getAllEmployeeRoomPage(employeeRoomSearchDto));
            } else {
                return responseFactory.getResponse(employeeRoomService.getAllEmployeeRoomList());
            }
        } catch (Exception e) {
            log.error("Error in getting user room list {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }


  @GetMapping(value =
    {"/department/{departmentId}",
    "/department/{departmentId}/employeeType/{employeeType}"
    })
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<List<EmployeeRoomProjection>>> getAllEmployeeRoomByDepartmentIdOrEmployeeType(
    @PathVariable String departmentId,
    @PathVariable(required = false) String employeeType) {
    try {
      return responseFactory.getResponse(
        employeeRoomService.getAllEmployeeRoomByDepartmentIdOrEmployeeType(departmentId,employeeType)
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


