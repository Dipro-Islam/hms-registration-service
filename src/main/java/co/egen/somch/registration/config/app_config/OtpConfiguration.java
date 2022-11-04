package co.egen.somch.registration.config.app_config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "otp")
@Getter
@Setter
public class OtpConfiguration {
  private int expirationTime;
}
