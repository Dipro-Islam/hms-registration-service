package co.egen.somch.registration.controller.response_dto;

import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class DepartmentWithRoomListResponse {

    private String departmentId;
    private String departmentName;
    
    private List<RoomResponse> roomResponseList;
}
