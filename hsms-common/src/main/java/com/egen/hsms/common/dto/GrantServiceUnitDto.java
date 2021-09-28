package com.egen.hsms.common.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Getter
@Setter
@ToString
public class GrantServiceUnitDto {

    private Long id;
    @NotNull
    private Long userId;
    @NotNull
    private Long serviceUnitId;
    private Integer defaultInd;
    private Integer sampleReceiveInd;
    private Integer saveInd;
    private Integer verifyInd;
    private Integer finalizeInd;
    private Integer previewInd;
    private Integer printFinalInd;
    private Integer resultEditInd;
    private Integer allSuInd;
    private String username;
    private String serviceUnitName;
    private Integer status;


}
