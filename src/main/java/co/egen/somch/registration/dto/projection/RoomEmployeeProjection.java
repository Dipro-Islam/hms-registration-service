package co.egen.somch.registration.dto.projection;

import co.egen.somch.registration.enums.EmployeeTypeEnum;
import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class RoomEmployeeProjection {

	//room
	private String roomId;
	private String roomName;
	
	//employee
	private String employeeId;
	private String fullName;

	
	@QueryProjection
	public RoomEmployeeProjection(String roomId, String roomName, String employeeId, String fullName) {
		this.roomId = roomId;
		this.roomName = roomName;
		this.employeeId = employeeId;
		this.fullName = fullName;
	}
}
