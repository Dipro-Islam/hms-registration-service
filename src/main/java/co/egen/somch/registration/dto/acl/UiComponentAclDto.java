package co.egen.somch.registration.dto.acl;

import co.egen.somch.registration.enums.UiComponentAclTypeEnum;
import lombok.*;
import lombok.experimental.Accessors;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class UiComponentAclDto {

    private String id;
    private String name;
    private UiComponentAclTypeEnum type;
    private Integer level;
    private String parentRefId;
    private List<UiComponentAclDto> uiComponentAclDtoList;
    private Boolean expanded;
    private Boolean selected;

}
