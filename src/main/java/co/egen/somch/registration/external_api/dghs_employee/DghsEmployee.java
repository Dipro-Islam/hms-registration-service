package co.egen.somch.registration.external_api.dghs_employee;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class DghsEmployee {

  private String name;
  private String url;
  private Integer id;
  private String code;
  private Integer active;
  private LocalDateTime birthDate;
  @JsonProperty("profile_pic_path")
  private String profilePicPath;
  private String gender;
  private DghsOrganization organization;
  private List<DghsIdentifier> identifiers;
  private List<DghsTelecom> telecom;
  private DghsAddress address;
  private DghsProperty properties;

}
