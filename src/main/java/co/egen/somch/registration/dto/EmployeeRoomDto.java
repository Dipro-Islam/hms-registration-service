package co.egen.somch.registration.dto;

import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Data
@ToString
public class EmployeeRoomDto {

    private Long id;

    @NotNull
    private String userId;

    private UserDto user;

    @NotNull
    private Long roomId;

    private RoomDto room;

    private Integer status;
    
    private Integer state;
}
