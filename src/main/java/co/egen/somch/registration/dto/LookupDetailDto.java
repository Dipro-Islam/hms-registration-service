package co.egen.somch.registration.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;


@Getter
@Setter
public class LookupDetailDto {

    private String id;
    @NotEmpty
    private String name;
    private String lookupListDesc;
    @NotNull
    private Long lookupId;
    private Long lookupListParentId;
    private Integer serialNo;
    private Integer status;
}
