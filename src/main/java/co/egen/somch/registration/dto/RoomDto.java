package co.egen.somch.registration.dto;

import co.egen.somch.registration.entity.DepartmentRoom;
import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;


@Data
@NoArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
public class RoomDto {
    private String id;
    private String name;
    private String description;
    private Integer capacity;
    private String size;
    private String floorName;
    
    private List<DepartmentRoomDto> departmentRoomList;
    
    public RoomDto(String id) {
        this.id = id;
    }
}
