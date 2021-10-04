package com.egen.hsms.common.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Getter
@Setter
@ToString
public class LookupMapDto {

    private Long id;
    @NotNull
    private Long userId;
    @NotNull
    private Long roomId;
    private Long serviceUnitId;
    private String lookupMapDescription;
    private Integer serialNo;
    private Long lookupId;
    private Integer status;
    private RoomDto roomDto;

}
