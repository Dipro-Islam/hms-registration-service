package co.egen.somch.registration.external_api.nid_verify;

import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PermanentHouseholdNo {
  private String division;
  private String district;
  private String upazilla;
  private String unionOrWard;
  private String mouzaOrMoholla;
  private String villageOrRoad;
  private String houseOrHoldingNo;
  private String address_line;
}
