package co.egen.somch.registration.external_api.dghs_employee;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class DghsTelecom {
  private String system;
  private String value;
}
