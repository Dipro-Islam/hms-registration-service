package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.DepartmentRoomDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.DepartmentRoomSearchDto;
import co.egen.somch.registration.dto.projection.DepartmentRoomProjection;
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
@RequestMapping(path = "/department-room", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class DepartmentRoomController {

    private final DepartmentRoomService departmentRoomService;
    private final ApiResponseEntityFactory responseFactory;

    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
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

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<DepartmentRoomDto>> update(
        @PathVariable String id,
        @Valid @RequestBody DepartmentRoomDto departmentRoomDto) {
        try {
            log.info("update user room info with user id [{}] and room id [{}]",
                departmentRoomDto.getDepartment().getId(), departmentRoomDto.getRoom().getId());
            DepartmentRoomDto savedDepartmentRoomDto = departmentRoomService.update(id, departmentRoomDto);
            return responseFactory.updateResponse("Department room updated success", savedDepartmentRoomDto);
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
            log.info("Deleting Department room with id [%s]", id);
            departmentRoomService.disableDepartmentRoom(id);

            return responseFactory.deleteResponse("Successfully Deleted");
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in department room delete {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<DepartmentRoomProjection>> getById(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(departmentRoomService.getDepartmentRoomById(id));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in getting department room info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<DepartmentRoomProjection>>> getAllDepartmentRoom(@RequestBody DepartmentRoomSearchDto departmentRoomSearchDto) {
        try {
            if(Objects.nonNull(departmentRoomSearchDto.getPage())) {
                return responseFactory.getResponse(departmentRoomService.getAllDepartmentRoomPage(departmentRoomSearchDto));
            } else {
                return responseFactory.getResponse(departmentRoomService.getAllDepartmentRoomList());
            }
        } catch (Exception e) {
            log.error("Error in getting user room list {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

  @GetMapping("/employee/{employeeId}/employeeType/{employeeType}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<List<DepartmentRoomProjection>>> getRoomListByEmployeeIdAndType(
    @PathVariable String employeeId, @PathVariable String employeeType) {
    try {
      return responseFactory.getResponse(
        departmentRoomService.getDepartmentRoomListByEmployeeIdAndType(employeeId,employeeType)
      );
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting room info by departmentId {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/getByEmployeeId")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<List<DepartmentRoomProjection>>>
  getAllDepartmentRoomByEmployeeId(Principal principal) {
    try {

      //todo: need to rewrite the service. value is fixed now. need employee id form security.
      System.out.println(principal.getName());
      String employeeId ="c9cbb788-962e-43b3-b2fd-ed3b9267cf21";
      return responseFactory.getResponse(departmentRoomService.getByEmployeeId(employeeId));
    } catch (Exception e) {
      log.error("Error in EmployeeDepartment search  {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

}


