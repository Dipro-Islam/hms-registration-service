package co.egen.somch.registration.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;


@Getter
@Setter
@ToString
public class RoomDto {

    private String id;
    private String roomUid;
    @NotBlank
    private String roomName;
    private String roomDescription;
    private Long floorLookupListId;
    private Integer roomCapacity;
    private String size;
    @NotNull
    private String departmentId;
    private DepartmentDto department;
    private Integer waitingRoomDisplay;
    private Long roomCategoryLookupListId;
    private String floorName;
    private Integer otInd;
    private Integer opdInd;
    private Integer status;
}
