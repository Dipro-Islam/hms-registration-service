package co.egen.somch.registration.security_config;


import co.egen.somch.common.dto.registration_service.ApiInfoDto;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.common.security_config.PermissionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Service
public class PermissionServiceImpl implements PermissionService {

  public List<String> getAllAccessRoleList() {
    return List.of("system-admin");
  }

  public List<ApiInfoDto> getPermitAllUriList() {
    List<ApiInfoDto> permitAllApiInfoDtoList = List.of(
      new ApiInfoDto("get", "/api/v1/registration/swagger-ui/index.html"),
      new ApiInfoDto("get", "/api/v1/registration/swagger-ui/swagger-ui.css"),
      new ApiInfoDto("get", "/api/v1/registration/swagger-ui/swagger-ui-bundle.js"),
      new ApiInfoDto("get", "/api/v1/registration/swagger-ui/swagger-ui-standalone-preset.js"),
      new ApiInfoDto("get", "/api/v1/registration/swagger-ui/index.css"),
      new ApiInfoDto("get", "/api/v1/registration/swagger-ui/swagger-initializer.js"),
      new ApiInfoDto("get", "/api/v1/registration/v3/api-docs/swagger-config"),
      new ApiInfoDto("get", "/api/v1/registration/swagger-ui/favicon-32x32.png"),
      new ApiInfoDto("get", "/api/v1/registration/v3/api-docs"),

      new ApiInfoDto("post", "/api/v1/registration/test1"),
      new ApiInfoDto("post", "/api/v1/registration/test2"),
      new ApiInfoDto("post", "/api/v1/registration/test-with-out-auth"),
      new ApiInfoDto("post", "/api/v1/registration/patient-account/is-exist"),
      new ApiInfoDto("post", "/api/v1/registration/patient-account/send-otp"),
      new ApiInfoDto("post", "/api/v1/registration/patient-account/verify-otp"),
      new ApiInfoDto("post", "/api/v1/registration/patient-account"),
      new ApiInfoDto("post", "/api/v1/registration/patient-account/forget-password-update"),
      new ApiInfoDto("post", "/api/v1/registration/patient-account/send-forget-password-otp"),
      new ApiInfoDto("post", "/api/v1/registration/patient-account/verify-forget-password-otp"),
      new ApiInfoDto("post", "/api/v1/registration/client-app-version"),

      new ApiInfoDto("post", "/api/v1/registration/mobile-app-version/get-latest-mobile-app-number"),
      new ApiInfoDto("get", "/api/v1/registration/actuator/prometheus")

    );
    return permitAllApiInfoDtoList;
  }

  public List<ApiInfoDto> getAuthenticateOnlyUriList() {
    List<ApiInfoDto> permitAllApiInfoDtoList = List.of(
        new ApiInfoDto("post", "/api/v1/file/file-upload"),
        new ApiInfoDto("get", "/api/v1/registration/employee"),
        new ApiInfoDto("post", "/api/v1/registration/employee/search"),
        new ApiInfoDto("put", "/api/v1/registration/employee/profile"),
        new ApiInfoDto("get", "/api/v1/registration/employee/employeeTypeList"),
        new ApiInfoDto("post", "/api/v1/registration/role/current-employee-role"),
        new ApiInfoDto("post", "/api/v1/registration/lookup-detail/byEnumKeyList"),
        new ApiInfoDto("post", "/api/v1/registration/department/search"),
        new ApiInfoDto("post", "/api/v1/registration/file-upload-download/employee-profile-image-upload")
    );

    return permitAllApiInfoDtoList;
  }


}
