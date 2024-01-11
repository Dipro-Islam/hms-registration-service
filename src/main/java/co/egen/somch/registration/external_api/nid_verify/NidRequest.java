package co.egen.somch.registration.external_api.nid_verify;

import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class NidRequest {

  private String performer = "";

  private String nidOrBrn;

  private String type;

  private String name;

  private String dob;

}
