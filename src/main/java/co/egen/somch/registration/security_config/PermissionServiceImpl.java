package co.egen.somch.registration.security_config;


import co.egen.somch.common.dto.registration_service.ApiInfoDto;
import co.egen.somch.common.security_config.PermissionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PermissionServiceImpl implements PermissionService {

  public List<String> getAllAccessRoleList(){
    return List.of("system-admin"  );
  }

  public List<ApiInfoDto> getPermitAllUriList(){
    List<ApiInfoDto> permitAllApiInfoDtoList= List.of(
      new ApiInfoDto("post","/api/v1/registration/test-with-out-auth"),
      new ApiInfoDto("post","/api/v1/registration/patient-account/is-exist"),
      new ApiInfoDto("post","/api/v1/registration/patient-account/send-otp"),
      new ApiInfoDto("post","/api/v1/registration/patient-account/verify-otp"),
      new ApiInfoDto("post","/api/v1/registration/patient-account")
    );

    return permitAllApiInfoDtoList;
  }

  public List<ApiInfoDto> getAuthenticateOnlyUriList(){
    List<ApiInfoDto> permitAllApiInfoDtoList= List.of(
      new ApiInfoDto("post","/api/v1/registration/role/current-employee-role")
    );

    return permitAllApiInfoDtoList;
  }


}
