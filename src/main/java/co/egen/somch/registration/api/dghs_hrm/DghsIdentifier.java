package co.egen.somch.registration.api.dghs_hrm;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class DghsIdentifier {
  private String system;
  private String value;
}
