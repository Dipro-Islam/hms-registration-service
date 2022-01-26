package co.egen.somch.registration.dto;

import lombok.*;
import lombok.experimental.Accessors;
import javax.validation.constraints.NotBlank;


@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
@AllArgsConstructor
public class RoomDto {
    
    private String id;
    @NotBlank
    private String name;
    private String description;
    private Integer capacity;
    private String size;
    private String floorName;
}
