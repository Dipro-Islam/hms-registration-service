package co.egen.somch.registration.external_api.nid_verify;

import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class NidHealthIdRequestResponse {


  private String nidBrnType;   // nid , brn
  private String nidBrn;
  private String hid;

}
