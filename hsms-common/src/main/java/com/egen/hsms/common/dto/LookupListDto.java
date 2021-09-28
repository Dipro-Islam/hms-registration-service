package com.egen.hsms.common.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;


@Getter
@Setter
public class LookupListDto {

    private Long id;
    @NotBlank
    @Size(min=2, message = "must be greater then 2")
    private String lookupListName;
    private String lookupListDesc;
    private Long lookupId;
    private Long lookupListParentId;
    private Integer serialNo;
    private Integer defaultInd;
    private Integer status;
}
