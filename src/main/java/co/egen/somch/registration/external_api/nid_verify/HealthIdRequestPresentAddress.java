package co.egen.somch.registration.external_api.nid_verify;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class HealthIdRequestPresentAddress {
  private String division_id;
  private String district_id;
  private String upazila_id;
  private String address_line;
}
