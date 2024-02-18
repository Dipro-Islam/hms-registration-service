package co.egen.somch.registration.config.app_config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "app")
@Getter
@Setter
public class AppConfiguration {

  private int clientAppVersion;
  private int otpExpirationTime;

  private String androidAppLocation;
  private String iosAppLocation;
  private int mobileAppLatestVersionNumber;

}
