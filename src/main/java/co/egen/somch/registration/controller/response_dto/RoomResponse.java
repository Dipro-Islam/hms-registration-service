package co.egen.somch.registration.controller.response_dto;

import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class RoomResponse {

    private String roomId;
    private String roomName;
    private String description;
    private Integer capacity;
}
