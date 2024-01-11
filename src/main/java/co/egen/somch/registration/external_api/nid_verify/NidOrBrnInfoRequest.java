package co.egen.somch.registration.external_api.nid_verify;

import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class NidOrBrnInfoRequest {

  private String performer = "";

  private String nidOrBrn;

  private String type; // nid_verify  brn

  private String name;

  private String dob;

}
