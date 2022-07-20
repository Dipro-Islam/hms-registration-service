package co.egen.somch.registration.controller.response_dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class DepartmentWithRoomListResponse {

    private String departmentId;
    private String departmentName;
    
    private List<RoomResponse> roomResponseList;
}
