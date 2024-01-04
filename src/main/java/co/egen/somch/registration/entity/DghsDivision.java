package co.egen.somch.registration.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import lombok.experimental.Accessors;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "reg_dghs_division")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class DghsDivision extends Auditable{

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
}
