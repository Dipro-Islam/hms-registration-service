package co.egen.somch.registration.external_api.nid_verify;


import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class NidCredentialDto {

  private String email;
  private String password;

  private String access_token;

}
