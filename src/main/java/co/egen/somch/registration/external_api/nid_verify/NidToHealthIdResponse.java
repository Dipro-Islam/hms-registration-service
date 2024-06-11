package co.egen.somch.registration.external_api.nid_verify;

import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class NidToHealthIdResponse {

  private Integer http_status;
  private List<NidToHealthIdResultResponse> results;
}
