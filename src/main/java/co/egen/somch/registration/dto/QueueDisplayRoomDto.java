package co.egen.somch.registration.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class QueueDisplayRoomDto {
    private String id;
    private RoomDto room;
    private String roomId;
    private LookupDetailDto lookupDetail;
    private String lookupDetailId;

}
