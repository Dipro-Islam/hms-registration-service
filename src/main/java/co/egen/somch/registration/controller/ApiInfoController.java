package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.ApiInfoSearchByRoleApiInfoDto;
import co.egen.somch.registration.controller.request_dto.ApiInfoSearchDto;
import co.egen.somch.registration.controller.request_dto.RoleApiInfoSearchDto;
import co.egen.somch.registration.dto.acl.ApiInfoDto;
import co.egen.somch.registration.dto.acl.RoleApiInfoDto;
import co.egen.somch.registration.service.ApiInfoService;
import co.egen.somch.registration.service.RoleApiInfoService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/api-info")
@Slf4j
@AllArgsConstructor
public class ApiInfoController {

  private final ApiResponseEntityFactory responseFactory;
  private final ApiInfoService apiInfoService;

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<ApiInfoDto>>> searchApiInfo(
    @RequestBody ApiInfoSearchDto apiInfoSearchDto) {
    try {
        return responseFactory.getResponse(apiInfoService.searchApiInfo(apiInfoSearchDto));
    } catch (Exception e) {
      log.error("Error in searchRoleApiInfo {}", e.getMessage());
      e.printStackTrace();
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search/by-role-api-info")
  public ResponseEntity<ApiResponse<Page<ApiInfoDto>>> searchApiInfoByRoleApiInfo(
    @RequestBody ApiInfoSearchByRoleApiInfoDto apiInfoSearchByRoleApiInfoDto) {
    try {
        return responseFactory.getResponse(apiInfoService.searchApiInfoByRoleApiInfo(apiInfoSearchByRoleApiInfoDto));
    } catch (Exception e) {
      log.error("Error in searchRoleApiInfo {}", e.getMessage());
      e.printStackTrace();
      return responseFactory.errorResponse("Error");
    }
  }

}
