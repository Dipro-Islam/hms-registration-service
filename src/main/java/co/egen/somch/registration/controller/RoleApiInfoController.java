package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.RoleApiInfoSearchDto;
import co.egen.somch.registration.dto.acl.RoleApiInfoDto;
import co.egen.somch.registration.service.RoleApiInfoService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping(path = "/role-api-info")
@Slf4j
@AllArgsConstructor
public class RoleApiInfoController {

  private final ApiResponseEntityFactory responseFactory;
  private final RoleApiInfoService roleApiInfoService;

  @PostMapping("/save/list")
  public ResponseEntity<ApiResponse<List<RoleApiInfoDto>>> saveList(
    @Valid @RequestBody List<RoleApiInfoDto> roleApiInfoDtoList) {
    try {
      return responseFactory.saveResponse(
        "roleApiInfo save success", roleApiInfoService.saveRoleApiInfoList(roleApiInfoDtoList));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in roleApiInfo {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
  @PostMapping()
  public ResponseEntity<ApiResponse<RoleApiInfoDto>> save(@Valid @RequestBody RoleApiInfoDto roleApiInfoDto) {
    try {
      return responseFactory.saveResponse(
        "roleApiInfo save success", roleApiInfoService.saveRoleApiInfo(roleApiInfoDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in roleApiInfo {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<RoleApiInfoDto>> update(
    @PathVariable("id") String id,
    @Valid @RequestBody RoleApiInfoDto roleApiInfoDto) {
    try {
      return responseFactory.updateResponse("updated successfully",
        roleApiInfoService.updateRoleApiInfo(id, roleApiInfoDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in roleApiInfo {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
    try {
      roleApiInfoService.disableRoleApiInfo(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in roleApiInfo {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<RoleApiInfoDto>>> searchRoleApiInfo(
    @RequestBody RoleApiInfoSearchDto roleApiInfoSearchDto) {
    try {
      return responseFactory.getResponse(roleApiInfoService.searchRoleApiInfo(roleApiInfoSearchDto));
    } catch (Exception e) {
      log.error("Error in searchRoleApiInfo {}", e.getMessage());
      e.printStackTrace();
      return responseFactory.errorResponse("Error");
    }
  }


}
