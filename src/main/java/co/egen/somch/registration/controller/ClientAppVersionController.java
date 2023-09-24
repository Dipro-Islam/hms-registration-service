package co.egen.somch.registration.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseCode;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.config.app_config.ApiResponseExt;
import co.egen.somch.registration.config.app_config.AppConfiguration;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping
@Slf4j
@RequiredArgsConstructor
public class ClientAppVersionController {

  private final AppConfiguration appConfiguration;

  @PostMapping("/client-app-version")
  public ResponseEntity<ApiResponseExt<?>> clientAppVersion(@RequestParam("clientAppVersion") int clientAppVersion) {
//    System.out.println(clientAppVersion);
//    System.out.println(appConfiguration.getClientAppVersion());

    if (clientAppVersion != appConfiguration.getClientAppVersion()) {

      return new ResponseEntity(new ApiResponseExt(null, ApiResponseCode.CLIENT_APP_VERSION_ERROR.toString(),
        HttpStatus.INTERNAL_SERVER_ERROR.value(), Boolean.FALSE, "Update your app",
        this.appConfiguration.getAndroidAppLocation(), this.appConfiguration.getIosAppLocation()),
        new HttpHeaders(), HttpStatus.INTERNAL_SERVER_ERROR);
    } else {
      return new ResponseEntity(new ApiResponseExt(null, ApiResponseCode.FETCH_DATA_SUCCESS.toString(),
        HttpStatus.OK.value(), Boolean.TRUE, "Your app is up-to-date",
        this.appConfiguration.getAndroidAppLocation(), this.appConfiguration.getIosAppLocation()),
        new HttpHeaders(), HttpStatus.OK);
    }

  }

}
