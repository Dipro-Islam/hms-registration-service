package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.security.model.CurrentUser;
import co.egen.somch.common.security.model.CurrentUserProvider;
import co.egen.somch.registration.dto.DoctorRoomLogDto;
import co.egen.somch.registration.enums.DoctorRoomStatusEnum;
import co.egen.somch.registration.entity.DoctorRoomLog;
import co.egen.somch.registration.entity.Room;
import co.egen.somch.registration.entity.User;
import co.egen.somch.registration.repository.DepartmentRepository;
import co.egen.somch.registration.repository.DoctorRoomLogRepository;
import co.egen.somch.registration.repository.RoomRepository;
import co.egen.somch.registration.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.Objects;

@Service
@Slf4j
public class DoctorRoomLogService {
	
	private final CurrentUserProvider currentUserProvider;
	private final DoctorRoomLogRepository doctorRoomLogRepository;
	private final UserRepository userRepository;
	private final DepartmentRepository departmentRepository;
	private final RoomRepository roomRepository;
	
	@Autowired
	public DoctorRoomLogService(
		CurrentUserProvider currentUserProvider,
		DepartmentRepository departmentRepository,
		UserRepository userRepository,
		RoomRepository roomRepository,
		DoctorRoomLogRepository doctorRoomLogRepository) {
		this.currentUserProvider = currentUserProvider;
		this.userRepository = userRepository;
		this.roomRepository = roomRepository;
		this.doctorRoomLogRepository = doctorRoomLogRepository;
		this.departmentRepository = departmentRepository;
	}
	
	public DoctorRoomLog save(DoctorRoomLogDto doctorRoomLogDto) throws Exception{
		CurrentUser currentUser = currentUserProvider.getCurrentUser();
		/*Room room = roomRepository.findById(doctorRoomLogDto.getRoomId())
			.orElseThrow(()->new RuntimeException("Room Id not found"));
		if(!currentUser.getRooms().contains(room.getRoomUid())) {
			throw new Exception("Not Permit");
		}
		User user = userRepository.findByKeycloakUserId(currentUser.getUserId())
			.orElseThrow(()->new RuntimeException("Sever error no user session"));
		DoctorRoomLog doctorRoomLog = doctorRoomLogRepository
			.findCurrentUserLog(user.getId(),doctorRoomLogDto.getDepartmentId(),doctorRoomLogDto.getRoomId());
		log.info("Doctor room log call for updated {}",doctorRoomLogDto.getState());
		if(Objects.isNull(doctorRoomLog)) { 
			doctorRoomLog = new DoctorRoomLog();
			doctorRoomLog.setDepartment(departmentRepository.findById(doctorRoomLogDto.getDepartmentId())
				                            .orElseThrow(()->new Exception("Department not found")));
			doctorRoomLog.setRoom(room);
			doctorRoomLog.setUser(user);
			doctorRoomLog.setFullName(user.getName());
			doctorRoomLog.setStatus(1);
		}
		doctorRoomLog.setState(DoctorRoomStatusEnum.parse(doctorRoomLogDto.getState()));
		return doctorRoomLogRepository.save(doctorRoomLog);*/
		return null;
	}
	
	public DoctorRoomLog findById(String id) {
		return doctorRoomLogRepository
			.findById(id)
			.orElseThrow(() -> new NotFoundException(
				String.format("Not found with id [%s]", id)));
	}
	
	public DoctorRoomLog findByRoomId(String roomId) {
		/*CurrentUser currentUser = currentUserProvider.getCurrentUser();
		User user = userRepository.findByKeycloakUserId(currentUser.getUserId())
			.orElseThrow(()->new RuntimeException("Sever error no user session"));
		return doctorRoomLogRepository.findByUserIdAndRoomId(user.getId(), roomId)
			.orElseThrow(()->new RuntimeException("Room Id not found"));*/
		return null;

	}
	
}
