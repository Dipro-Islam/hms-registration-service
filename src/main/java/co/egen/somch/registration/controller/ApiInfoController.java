package co.egen.somch.registration.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.ApiInfoSearchByRoleApiInfoDto;
import co.egen.somch.registration.controller.request_dto.ApiInfoSearchDto;
import co.egen.somch.registration.dto.acl.ApiInfoDto;
import co.egen.somch.registration.service.ApiInfoService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/api-info")
@Slf4j
@AllArgsConstructor
public class ApiInfoController {

  private final ApiResponseEntityFactory responseFactory;
  private final ApiInfoService apiInfoService;

  @PostMapping("/save-list")
  public ResponseEntity<ApiResponse<List<ApiInfoDto>>> searchApiInfo(
    @RequestBody List<ApiInfoDto> apiInfoDtoList) {
    try {
        return responseFactory.getResponse(apiInfoService.saveList(apiInfoDtoList));
    } catch (Exception e) {
      log.error("Error in searchRoleApiInfo {}", e.getMessage());
      e.printStackTrace();
      return responseFactory.errorResponse("Error");
    }
  }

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
