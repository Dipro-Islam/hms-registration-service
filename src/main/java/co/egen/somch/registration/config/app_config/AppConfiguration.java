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

  private String dghsNidClientId;
  private String dghsNidXAuthToken;
  private String dghsNidEmail;
  private String dghsNidPassword;
  private String dghsNidAuthLink;
  private String dghsNidPerformer;

  private Boolean dghsNidValidateFlag;
  private String dghsNidPatientDataLink;

  private Boolean dghsHealthIdVerifyFlag;
  private String dghsHealthIdVerifyLink;

  private Boolean dghsHealthIdGenerationFlag;
  private String dghsHealthIdGenerationLink;

}
