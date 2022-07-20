package co.egen.somch.registration.configuration;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "opt")
@Getter
@Setter
public class AppConfiguration {
  private int expirationTime;
}
