package co.egen.somch.registration.external_api.dghs_employee;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class DghsOrganization {

  private String reference;
  private String display;
  private Integer id;
  private String code;
  private Double latitude;
  private Double longitude;
  @JsonProperty("division_id")
  private Integer divisionId;
  @JsonProperty("division_name")
  private String divisionName;
  @JsonProperty("district_id")
  private Integer districtId;
  @JsonProperty("district_name")
  private String districtName;
  @JsonProperty("upazila_id")
  private Integer upazilaId;
  @JsonProperty("upazila_name")
  private String upazilaName;
}
