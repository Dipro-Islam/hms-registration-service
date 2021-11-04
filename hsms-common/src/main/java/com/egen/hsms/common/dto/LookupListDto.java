package com.egen.hsms.common.dto;

import com.egen.hsms.common.entity.Lookup;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;


@Getter
@Setter
public class LookupListDto {

    private Long id;
    @NotEmpty
    private String lookupListName;
    private String lookupListDesc;
    @NotNull
    private Long lookupId;
    private Lookup lookup;
    private Long lookupListParentId;
    private Integer serialNo;
    private Integer defaultInd;
    private Integer status;
}
