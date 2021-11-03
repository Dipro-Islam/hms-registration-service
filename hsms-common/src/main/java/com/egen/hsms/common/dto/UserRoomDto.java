package com.egen.hsms.common.dto;

import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Data
@ToString
public class UserRoomDto {

    private Long id;

    @NotNull
    private Long userId;

    @NotNull
    private Long roomId;

    private Integer status;
    
    private Integer state;
}
