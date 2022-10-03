package co.egen.somch.registration.dto.acl;

import co.egen.somch.registration.entity.RoleApiInfo;
import lombok.*;
import lombok.experimental.Accessors;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class ApiInfoDto {

    private String id;
    private String method;
    private String uri;
    private List<RoleApiInfoDto> roleApiInfoDtoList;

}
