package com.egen.hsms.common.dto;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class UserRoomDto {

    private Long id;
    private Long userId;
    private Long roomId;
    private Integer status;
}
