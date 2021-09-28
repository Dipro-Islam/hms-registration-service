package com.egen.hsms.common.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;

@Getter
@Setter
public class ServiceUnitDto {

    private Long id;
    @NotEmpty
    private String suUid;
    private Long suParentId;
    @NotEmpty
    private String suName;
    private String reportHeader;
    private Integer suHod;
    private Integer clinicalSuInd;
    private Integer medStoreInd;
    private Integer radiologyInd;
    private Integer pathologyInd;
    private Integer ipdInd;
    private Integer otInd;
    private Integer dentalInd;
    private Integer eyeInd;
    private Integer invStoreInd;
    private Integer defaultInd;
    private Integer cashPointInd;
    private Integer status;

}
