package co.egen.somch.registration.controller;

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
    return responseFactory.saveResponse(
      "roleApiInfo save success", roleApiInfoService.saveRoleApiInfoList(roleApiInfoDtoList));
  }

  @PostMapping()
  public ResponseEntity<ApiResponse<RoleApiInfoDto>> save(@Valid @RequestBody RoleApiInfoDto roleApiInfoDto) {
    return responseFactory.saveResponse(
      "roleApiInfo save success", roleApiInfoService.saveRoleApiInfo(roleApiInfoDto));
  }

  @PutMapping()
  public ResponseEntity<ApiResponse<RoleApiInfoDto>> update(
    @RequestParam("id") String id,
    @Valid @RequestBody RoleApiInfoDto roleApiInfoDto) {
    return responseFactory.updateResponse("updated successfully",
      roleApiInfoService.updateRoleApiInfo(id, roleApiInfoDto));
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<Object>> delete(@RequestParam("id") String id) {
    roleApiInfoService.disableRoleApiInfo(id);
    return responseFactory.deleteResponse();
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<RoleApiInfoDto>>> searchRoleApiInfo(
    @RequestBody RoleApiInfoSearchDto roleApiInfoSearchDto) {
    return responseFactory.getResponse(roleApiInfoService.searchRoleApiInfo(roleApiInfoSearchDto));
  }


}
