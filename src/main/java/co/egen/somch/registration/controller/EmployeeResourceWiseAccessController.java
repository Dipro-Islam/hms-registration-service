package co.egen.somch.registration.controller;

import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessDto;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.EmployeeListByResourceListSearchDto;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.registration.controller.request_dto.RoomAccessSearchDto;
import co.egen.somch.registration.dto.projection.*;
import co.egen.somch.registration.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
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
    employeeResourceWiseAccessService.save(employeeResourceWiseAccessDto);
    return responseFactory.saveResponse("Save Successfully");
  }

  @PutMapping("/update")
  public ResponseEntity<ApiResponse<Object>> update(
    @RequestBody EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    employeeResourceWiseAccessService.update(employeeResourceWiseAccessDto);
    return responseFactory.saveResponse("Update Successfully");
  }

  @PutMapping("/update-default")
  public ResponseEntity<ApiResponse<Object>> updateDefault(
    @RequestBody EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    employeeResourceWiseAccessService.updateDefault(employeeResourceWiseAccessDto);
    return responseFactory.saveResponse("Default Updated Successfully");
  }

  @PostMapping("/delete")
  public ResponseEntity<ApiResponse<Boolean>> delete(
    @RequestBody EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    employeeResourceWiseAccessService.delete(employeeResourceWiseAccessDto);
    return responseFactory.saveResponse("Deleted Successfully",true);
  }

  // ###use_pagination
  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<EmployeeResourceWiseAccessDto>>> searchEmployeeResourceAccessPage(
    @RequestBody EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {
    if (Objects.nonNull(employeeResourceWiseAccessSearchDto.getPage())) {
      return responseFactory.getResponse(
        employeeResourceWiseAccessService.searchEmployeeResourceWiseAccessPage(employeeResourceWiseAccessSearchDto));
    } else {
      return responseFactory.getResponse(
        employeeResourceWiseAccessService.searchEmployeeResourceWiseAccessList(employeeResourceWiseAccessSearchDto));
    }
  }

  /*@PostMapping("/store-access-save")
  public ResponseEntity<ApiResponse<Object>> storeAccessSave(
    @RequestBody EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    return responseFactory.saveResponse("save successfully",
      employeeResourceWiseAccessService.storeAccessSave(employeeResourceWiseAccessDto));
  } */

  @PutMapping("/store-access-update")
  public ResponseEntity<ApiResponse<EmployeeResourceWiseAccessDto>> storeAccessUpdate(
    @RequestBody EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    return responseFactory.updateResponse("update successfully",
      employeeResourceWiseAccessService.storeAccessUpdate(employeeResourceWiseAccessDto));
  }

  @PostMapping("/search-by-resource")
  public ResponseEntity<ApiResponse<Page<EmployeeResourceWiseAccessProjection>>> searchResourceWiseAccess(
    @RequestBody EmployeeResourceWiseAccessSearchDto searchDto) {
    return responseFactory.getResponse(
      employeeResourceWiseAccessService.resourceWiseAccessPage(searchDto));
  }

  // ###use_pagination
  @GetMapping("/branchListByCurrentEmployee")
  public ResponseEntity<ApiResponse<Page<EmployeeBranchProjection>>> branchListByCurrentEmployee() {
    return responseFactory.getResponse(employeeResourceWiseAccessServiceForBranch.branchListByCurrentEmployee());
  }

  // ###use_pagination
  @GetMapping("/employeeListByBranchList")
  public ResponseEntity<ApiResponse<Page<EmployeeBranchProjection>>> employeeListByBranchList(List<String> branchList) {
    return responseFactory.getResponse(
      employeeResourceWiseAccessServiceForBranch.employeeListByBranchList(branchList));
  }

  // ###use_pagination
  @PostMapping("/departmentListByCurrentEmployee")
  public ResponseEntity<ApiResponse<List<EmployeeDepartmentProjection>>> departmentListByCurrentEmployee(
    @RequestBody List<ResourceWiseAccessEnum> resourceWiseAccessEnumList) {
    return responseFactory.getResponse(
      employeeResourceWiseAccessServiceForDepartment.departmentListByCurrentEmployee(resourceWiseAccessEnumList));
  }

  // ###use_pagination
  @PostMapping("/employeeListByDepartmentList")
  public ResponseEntity<ApiResponse<Page<EmployeeDepartmentProjection>>> employeeListByDepartmentList(
    @RequestBody EmployeeListByResourceListSearchDto employeeListByResourceListSearchDto) {
    return responseFactory.getResponse(
      employeeResourceWiseAccessServiceForDepartment.employeeListByDepartmentList(employeeListByResourceListSearchDto));
  }

  // ###use_pagination
  @PostMapping("/roomListByCurrentEmployeeAndDepartment")
  public ResponseEntity<ApiResponse<List<EmployeeRoomProjection>>> roomListByCurrentEmployeeAndDepartment(
    @RequestBody RoomAccessSearchDto roomAccessSearchDto) {
    return responseFactory.getResponse(
      employeeResourceWiseAccessServiceForRoom.roomListByCurrentEmployeeAndDepartment(roomAccessSearchDto));
  }

  // ###use_pagination
  @PostMapping("/roomListByCurrentEmployee")
  public ResponseEntity<ApiResponse<List<EmployeeRoomProjection>>> roomListByCurrentEmployee(
    @RequestBody List<ResourceWiseAccessEnum> resourceWiseAccessEnumList) {
    return responseFactory.getResponse(
      employeeResourceWiseAccessServiceForRoom.roomListByCurrentEmployee(resourceWiseAccessEnumList));
  }

  // ###use_pagination
  @PostMapping("/employee-wise-room")
  public ResponseEntity<ApiResponse<Page<EmployeeRoomProjection>>> getEmployeeWiseRoom(
    @RequestBody EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {
    return responseFactory.getResponse(
      employeeResourceWiseAccessServiceForRoom.getEmployeeWiseRoom(employeeResourceWiseAccessSearchDto));
  }

  // ###use_pagination
  @PostMapping("/employeeListByCurrentEmployee")
  public ResponseEntity<ApiResponse<List<EmployeeWiseEmployeeProjection>>> employeeListByCurrentEmployee(
    @RequestBody EmployeeListByResourceListSearchDto employeeListByResourceListSearchDto) {
    return responseFactory.getResponse(
      employeeResourceWiseAccessServiceForEmployee.employeeListByCurrentEmployee(employeeListByResourceListSearchDto));
  }

  // ###use_pagination
  @PostMapping("/employee-wise-employee")
  public ResponseEntity<ApiResponse<Page<EmployeeWiseEmployeeProjection>>> getEmployeeWiseEmployee(
    @RequestBody EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {
    return responseFactory.getResponse(
      employeeResourceWiseAccessServiceForEmployee.employeeListByEmployeeList(employeeResourceWiseAccessSearchDto));
  }

  // ###use_pagination
  @PostMapping("/storeListByCurrentEmployee")
  public ResponseEntity<ApiResponse<List<EmployeeStoreProjection>>> storeListByCurrentEmployee(
    @RequestBody List<ResourceWiseAccessEnum> resourceWiseAccessEnumList) {
    return responseFactory.getResponse(
      employeeResourceWiseAccessServiceForStore.storeListByCurrentEmployee(resourceWiseAccessEnumList));
  }

  // ###use_pagination
  @PostMapping("/employee-wise-store")
  public ResponseEntity<ApiResponse<Page<EmployeeStoreProjection>>> getEmployeeWiseStore(
    @RequestBody EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {
    return responseFactory.getResponse(
      employeeResourceWiseAccessServiceForStore.getEmployeeWiseStore(employeeResourceWiseAccessSearchDto));
  }

  @PostMapping("/authority-transfer-save")
  public ResponseEntity<ApiResponse<EmployeeResourceWiseAccessDto>> authorityTransferSave(
    @RequestBody EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    employeeResourceWiseAccessService.authorityTransferSave(employeeResourceWiseAccessDto);
    return responseFactory.saveResponse("save successfully");
  }

  @PutMapping("/authority-transfer-update")
  public ResponseEntity<ApiResponse<EmployeeResourceWiseAccessDto>> authorityTransferUpdate(
    @RequestBody EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    employeeResourceWiseAccessService.authorityTransferUpdate(employeeResourceWiseAccessDto);
    return responseFactory.saveResponse("save successfully");
  }

  @GetMapping("/id")
  public ResponseEntity<ApiResponse<EmployeeResourceWiseAccessDto>> getResourceWiseAccessInfoById(
    @RequestParam String id) {
    EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto =
      employeeResourceWiseAccessService.getResourceWiseAccessInfo(id);
    return responseFactory.getResponse(employeeResourceWiseAccessDto);
  }

}
