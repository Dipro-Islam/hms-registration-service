package co.egen.somch.registration.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.Column;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;


@Getter
@Setter
@ToString
public class RoomDto {
    
    private String id;
    @NotBlank
    private String name;
    private String description;
    private Integer capacity;
    private String size;
    private String floorName;
}
