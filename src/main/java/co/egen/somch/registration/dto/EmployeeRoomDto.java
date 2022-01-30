package co.egen.somch.registration.dto;

import lombok.*;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRoomDto {
    private String id;
    private String employeeId;
    private EmployeeDto employee;
    private String roomId;
    private RoomDto room;
}
