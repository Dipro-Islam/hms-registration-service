package com.egen.hsms.common.dto;

import com.egen.hsms.common.entity.Room;
import com.egen.hsms.common.entity.User;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonView;
import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Data
@ToString
public class UserRoomDto {

    private Long id;

    @NotNull
    private Long userId;

    private UserDto user;

    @NotNull
    private Long roomId;

    private RoomDto room;

    private Integer status;
    
    private Integer state;
}
