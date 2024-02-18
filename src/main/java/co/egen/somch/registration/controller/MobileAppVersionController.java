package co.egen.somch.registration.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.config.app_config.AppConfiguration;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/mobile-app-version")
@RequiredArgsConstructor
@Slf4j
public class MobileAppVersionController {

  private final ApiResponseEntityFactory responseFactory;
  private final AppConfiguration appConfiguration;

  @PostMapping("/get-latest-mobile-app-number")
  public ResponseEntity<ApiResponse<Integer>> currentAppNumber() {
    return responseFactory.getResponse(appConfiguration.getMobileAppLatestVersionNumber() );
  }

}
