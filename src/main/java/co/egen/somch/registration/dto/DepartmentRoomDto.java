package co.egen.somch.registration.dto;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@Builder
@NoArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
public class DepartmentRoomDto {
    private String id;
    private DepartmentDto department;
    private String departmentId;
    private RoomDto room;
    private String roomId;

    public DepartmentRoomDto(String id) {
        this.id = id;
    }
}
