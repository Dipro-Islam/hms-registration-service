package co.egen.somch.registration.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import lombok.experimental.Accessors;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "reg_dghs_upazila")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class DghsUpazila {

  @Id
  private String id;
  private String uuid;
  private String name;
  @Column(name = "name_bn")
  @JsonProperty("name_BN")
  private String nameBn;
  @Column(name = "combined_code")
  @JsonProperty("combinedcode")
  private String combinedCode;
  private Double latitude;
  private Double longitude;
  private String code;
  @Column(name = "division_id")
  @JsonProperty("division_id")
  private String divisionId;
  @JsonProperty("division_code")
  @Column(name = "division_code")
  private String divisionCode;
  @JsonProperty("division_name")
  @Column(name = "division_name")
  private String divisionName;

  @Column(name = "district_id")
  @JsonProperty("district_id")
  private String districtId;
  @JsonProperty("district_code")
  @Column(name = "district_code")
  private String districtCode;
  @JsonProperty("district_name")
  @Column(name = "district_name")
  private String districtName;

  @JsonProperty("citycorporation_id")
  @Column(name = "citycorporation_id")
  private String citycorporationId;
  @JsonProperty("citycorporation_code")
  @Column(name = "citycorporation_code")
  private String citycorporationCode;
  @Column(name = "citycorporation_name")
  @JsonProperty("citycorporation_name")
  private String citycorporationName;
}
