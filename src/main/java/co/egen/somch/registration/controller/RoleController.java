package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.controller.request_dto.RoleSearchDto;
import co.egen.somch.registration.dto.acl.RoleDto;
import co.egen.somch.registration.service.RoleService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/role")
@Slf4j
@AllArgsConstructor
public class RoleController {

  private final ApiResponseEntityFactory responseFactory;
  private final RoleService roleService;

  @PostMapping()
  public ResponseEntity<ApiResponse<RoleDto>> save(@Valid @RequestBody RoleDto roleDto) {
    try {
      return responseFactory.saveResponse(
        "role save success", roleService.saveRole(roleDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in role {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping()
  public ResponseEntity<ApiResponse<RoleDto>> update(
    @PathVariable("id") String id,  @Valid @RequestBody RoleDto roleDto) {
    try {
      return responseFactory.updateResponse("updated successfully", roleService.updateRole(id, roleDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in role {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<Object>> delete(@RequestParam("id") String id) {
    try {
      roleService.disableRole(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in role {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<RoleDto>>> searchRole(
    @RequestBody RoleSearchDto roleSearchDto) {
    try {
      return responseFactory.getResponse(roleService.searchRole(roleSearchDto));
    } catch (Exception e) {
      log.error("Error in searchRole {}", e.getMessage());
      e.printStackTrace();
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/current-employee-role")
  public ResponseEntity<ApiResponse<List<RoleDto>>> currentEmployeeRole(
    @RequestBody RoleSearchDto roleSearchDto) {
    try {
      OAuth2Authentication oAuth2Authentication=(OAuth2Authentication) SecurityContextHolder.getContext().getAuthentication();
      UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = (UsernamePasswordAuthenticationToken)oAuth2Authentication.getUserAuthentication();
      if(usernamePasswordAuthenticationToken.getAuthorities().parallelStream().anyMatch(e-> Objects.equals(e.getAuthority(),"super-admin"))){
        return responseFactory.getResponse(List.of(new RoleDto().setName("super-admin")));
      }

      return responseFactory.getResponse(roleService.currentEmployeeRole(roleSearchDto));
    } catch (Exception e) {
      log.error("Error in searchRole {}", e.getMessage());
      e.printStackTrace();
      return responseFactory.errorResponse("Error");
    }
  }

}
