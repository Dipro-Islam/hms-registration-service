package co.egen.somch.registration.dto;

import lombok.*;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
public class EmployeeRoomDto {
    private String id;
    private String employeeId;
    private EmployeeDto employee;
    private String roomId;
    private RoomDto room;

    public EmployeeRoomDto(String id) {
        this.id = id;
    }
}
