package com.egen.hsms.common.dto;

import lombok.Data;

@Data
public class UserRoomRest {

    private Long id;

    private UserDto user;

    private RoomDto room;

    private Integer status;
}
