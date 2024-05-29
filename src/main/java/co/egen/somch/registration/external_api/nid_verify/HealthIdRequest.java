package co.egen.somch.registration.external_api.nid_verify;

import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class HealthIdRequest {

  private String nid;

  private String given_name;

  private String gender;

  private String date_of_birth;

  private HealthIdRequestPresentAddress present_address;

  private HealthIdRequestPhoneNumber phone_number;

  private Boolean active = true;

  private Integer http_status;
  private String id;  // DGHS health id

}


