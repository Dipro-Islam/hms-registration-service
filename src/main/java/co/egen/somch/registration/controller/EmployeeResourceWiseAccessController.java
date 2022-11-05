package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessDto;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.config.controller_config.BadRequestHandler;
import co.egen.somch.registration.controller.request_dto.EmployeeListByResourceListSearchDto;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.registration.controller.request_dto.RoomAccessSearchDto;
import co.egen.somch.registration.dto.projection.EmployeeResourceWiseAccessProjection;
import co.egen.somch.registration.dto.projection.*;
import co.egen.somch.registration.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/employee-resource-wise-access", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class EmployeeResourceWiseAccessController extends BadRequestHandler {

  private final EmployeeResourceWiseAccessService employeeResourceWiseAccessService;
  private final EmployeeResourceWiseAccessServiceForBranch employeeResourceWiseAccessServiceForBranch;
  private final EmployeeResourceWiseAccessServiceForDepartment employeeResourceWiseAccessServiceForDepartment;
  private final EmployeeResourceWiseAccessServiceForRoom employeeResourceWiseAccessServiceForRoom;
  private final EmployeeResourceWiseAccessServiceForEmployee employeeResourceWiseAccessServiceForEmployee;
  private final EmployeeResourceWiseAccessServiceForStore employeeResourceWiseAccessServiceForStore;
  private final ApiResponseEntityFactory responseFactory;

  @PostMapping("/save")
  public ResponseEntity<ApiResponse<Object>> save(
    @RequestBody EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    try {
      if (employeeResourceWiseAccessService.save(employeeResourceWiseAccessDto)) {
        if (ObjectUtils.isNotEmpty(employeeResourceWiseAccessDto.getId())) {
          return responseFactory.saveResponse("Update Successfully");
        } else {
          return responseFactory.saveResponse("Save Successfully");
        }
      } else {
        return responseFactory.errorResponse("Duplicate cannot be saved");
      }
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in employeeResourceAccess {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/store-access-save")
  public ResponseEntity<ApiResponse<Object>> storeAccessSave(
    @RequestBody EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    try {
      return responseFactory.saveResponse("save successfully",
        employeeResourceWiseAccessService.storeAccessSave(employeeResourceWiseAccessDto));
    } catch (IllegalArgumentException e) {
      log.error("{}", e.getMessage());
      return responseFactory.errorResponse(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in EmployeeResourceWiseAccessController::storeAccessSave {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping("/store-access-update")
  public ResponseEntity<ApiResponse<Object>> storeAccessUpdate(
    @RequestBody EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    try {
      return responseFactory.updateResponse("update successfully",
        employeeResourceWiseAccessService.storeAccessUpdate(employeeResourceWiseAccessDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in EmployeeResourceWiseAccessController::storeAccessUpdate {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("permitAll")
  public ResponseEntity<ApiResponse<Page<EmployeeResourceWiseAccessDto>>> searchEmployeeResourceAccessPage(
    @RequestBody EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {
    try {
      if (Objects.nonNull(employeeResourceWiseAccessSearchDto.getPage())) {
        return responseFactory.getResponse(
          employeeResourceWiseAccessService.searchEmployeeResourceWiseAccessPage(employeeResourceWiseAccessSearchDto));
      } else {
        return responseFactory.getResponse(
          employeeResourceWiseAccessService.searchEmployeeResourceWiseAccessList(employeeResourceWiseAccessSearchDto));
      }
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in searchDepartment {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search-by-resource")
  @PreAuthorize("permitAll")
  public ResponseEntity<ApiResponse<Page<EmployeeResourceWiseAccessProjection>>> searchResourceWiseAccess(
    @RequestBody EmployeeResourceWiseAccessSearchDto searchDto) {
    try {
      return responseFactory.getResponse(
        employeeResourceWiseAccessService.resourceWiseAccessPage(searchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in EmployeeResourceWiseAccessController::searchResourceWiseAccess {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }


  @GetMapping("/branchListByCurrentEmployee")
  @PreAuthorize("permitAll")
  public ResponseEntity<ApiResponse<Page<EmployeeBranchProjection>>> branchListByCurrentEmployee() {
    try {
      return responseFactory.getResponse(employeeResourceWiseAccessServiceForBranch.branchListByCurrentEmployee());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in searchBranch {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/employeeListByBranchList")
  @PreAuthorize("permitAll")
  public ResponseEntity<ApiResponse<Page<EmployeeBranchProjection>>> employeeListByBranchList(List<String> branchList) {
    try {
      return responseFactory.getResponse(
        employeeResourceWiseAccessServiceForBranch.employeeListByBranchList(branchList));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in searchBranch {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/departmentListByCurrentEmployee")
  @PreAuthorize("permitAll")
  public ResponseEntity<ApiResponse<List<EmployeeDepartmentProjection>>> departmentListByCurrentEmployee(
    @RequestBody List<ResourceWiseAccessEnum> resourceWiseAccessEnumList) {
    try {
      return responseFactory.getResponse(
        employeeResourceWiseAccessServiceForDepartment.departmentListByCurrentEmployee(resourceWiseAccessEnumList));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in searchDepartment {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/employeeListByDepartmentList")
  @PreAuthorize("permitAll")
  public ResponseEntity<ApiResponse<Page<EmployeeDepartmentProjection>>> employeeListByDepartmentList(
    @RequestBody EmployeeListByResourceListSearchDto employeeListByResourceListSearchDto) {
    try {
      return responseFactory.getResponse(
        employeeResourceWiseAccessServiceForDepartment.employeeListByDepartmentList(employeeListByResourceListSearchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in searchDepartment {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/roomListByCurrentEmployee")
  @PreAuthorize("permitAll")
  public ResponseEntity<ApiResponse<List<EmployeeRoomProjection>>> roomListByCurrentEmployee(
    @RequestBody List<ResourceWiseAccessEnum> resourceWiseAccessEnumList) {
    try {
      return responseFactory.getResponse(
        employeeResourceWiseAccessServiceForRoom.roomListByCurrentEmployee(resourceWiseAccessEnumList));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in searchRoom {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/employee-wise-room")
  @PreAuthorize("permitAll")
  public ResponseEntity<ApiResponse<Page<EmployeeRoomProjection>>> getEmployeeWiseRoom(
    @RequestBody EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto
  ) {
    try {
      return responseFactory.getResponse(
        employeeResourceWiseAccessServiceForRoom.getEmployeeWiseRoom(employeeResourceWiseAccessSearchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in searchRoom {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }


  @PostMapping("/employeeListByCurrentEmployee")
  @PreAuthorize("permitAll")
  public ResponseEntity<ApiResponse<List<EmployeeWiseEmployeeProjection>>> employeeListByCurrentEmployee(
    @RequestBody EmployeeListByResourceListSearchDto employeeListByResourceListSearchDto) {
    try {
      return responseFactory.getResponse(
        employeeResourceWiseAccessServiceForEmployee.employeeListByCurrentEmployee(employeeListByResourceListSearchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in searchRoom {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/employee-wise-employee")
  @PreAuthorize("permitAll")
  public ResponseEntity<ApiResponse<Page<EmployeeWiseEmployeeProjection>>> getEmployeeWiseEmployee(
    @RequestBody EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto
  ) {
    try {
      return responseFactory.getResponse(
        employeeResourceWiseAccessServiceForEmployee.employeeListByEmployeeList(employeeResourceWiseAccessSearchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in searchRoom {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/storeListByCurrentEmployee")
  @PreAuthorize("permitAll")
  public ResponseEntity<ApiResponse<List<EmployeeStoreProjection>>> storeListByCurrentEmployee(
    @RequestBody List<ResourceWiseAccessEnum> resourceWiseAccessEnumList) {
    try {
      return responseFactory.getResponse(
        employeeResourceWiseAccessServiceForStore.storeListByCurrentEmployee(resourceWiseAccessEnumList));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in searchStore {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/employee-wise-store")
  @PreAuthorize("permitAll")
  public ResponseEntity<ApiResponse<Page<EmployeeStoreProjection>>> getEmployeeWiseStore(
    @RequestBody EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto
  ) {
    try {
      return responseFactory.getResponse(
        employeeResourceWiseAccessServiceForStore.getEmployeeWiseStore(employeeResourceWiseAccessSearchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in searchStore {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/roomListByCurrentEmployeeAndDepartment")
  @PreAuthorize("permitAll")
  public ResponseEntity<ApiResponse<List<EmployeeRoomProjection>>> roomListByCurrentEmployeeAndDepartment(
    @RequestBody RoomAccessSearchDto roomAccessSearchDto) {
    try {
      return responseFactory.getResponse(
        employeeResourceWiseAccessServiceForRoom.roomListByCurrentEmployeeAndDepartment(roomAccessSearchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in searchRoom {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/authority-transfer-save")
  public ResponseEntity<ApiResponse<EmployeeResourceWiseAccessDto>> authorityTransferSave(
    @RequestBody EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    try {
      employeeResourceWiseAccessService.authorityTransferSave(employeeResourceWiseAccessDto);
      return responseFactory.saveResponse("save successfully");
    } catch (IllegalArgumentException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.errorResponse(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in EmployeeResourceWiseAccessController::authorityTransferSave {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }


  @PutMapping("/authority-transfer-update")
  public ResponseEntity<ApiResponse<EmployeeResourceWiseAccessDto>> authorityTransferUpdate(
    @RequestBody EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    try {
      employeeResourceWiseAccessService.authorityTransferUpdate(employeeResourceWiseAccessDto);
      return responseFactory.saveResponse("save successfully");
    } catch (IllegalArgumentException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.errorResponse("Already Authority Transferred !!!");
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in EmployeeResourceWiseAccessController::authorityTransferSave {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/id")
  public ResponseEntity<ApiResponse<EmployeeResourceWiseAccessDto>> getResourceWiseAccessInfoById(
      @RequestParam String id) {
    try {
      EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto =
          employeeResourceWiseAccessService.getResourceWiseAccessInfo(id);
      return responseFactory.getResponse(employeeResourceWiseAccessDto);
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in EmployeeResourceWiseAccessController::getResourceWiseAccessInfoById {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }


}
