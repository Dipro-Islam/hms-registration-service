package com.egen.hsms.registration.service;


import java.math.BigInteger;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.egen.hsms.common.entity.Room;
import com.egen.hsms.common.entity.User;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.RoomRepository;
import com.egen.hsms.common.repository.UserRepository;
import com.egen.hsms.registration.dto.DoctorRoomLogDto;
import com.egen.hsms.registration.entity.DoctorRoomLog;
import com.egen.hsms.registration.entity.DoctorRoomStatus;
import com.egen.hsms.registration.repository.DoctorRoomLogRepository;
import com.egen.hsms.security.model.CurrentUser;
import com.egen.hsms.security.model.CurrentUserProvider;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class DoctorRoomLogService {
	
	private final CurrentUserProvider currentUserProvider;
	private final DoctorRoomLogRepository doctorRoomLogRepository;
	private final UserRepository userRepository;
	private final RoomRepository roomRepository;
	
	@Autowired
	public DoctorRoomLogService(CurrentUserProvider currentUserProvider,
								UserRepository userRepository,
								RoomRepository roomRepository,
	                            DoctorRoomLogRepository doctorRoomLogRepository) {
		this.currentUserProvider = currentUserProvider;
		this.userRepository = userRepository;
		this.roomRepository = roomRepository;
		this.doctorRoomLogRepository = doctorRoomLogRepository;
	}
	
	
	public DoctorRoomLog save(DoctorRoomLogDto doctorRoomLogDto) throws Exception{
		
		CurrentUser currentUser = currentUserProvider.getCurrentUser();
		Room room = roomRepository.findById(doctorRoomLogDto.getRoomId()).orElseThrow(()->new RuntimeException("Room Id not found"));
		if(!currentUser.getRooms().contains(room.getRoomUid())) {
			throw new Exception("Not Permit");
		}
		User user = userRepository.findByKeycloakUserId(currentUser.getUserId()).orElseThrow(()->new RuntimeException("Sever error no user session"));
		DoctorRoomLog doctorRoomLog = doctorRoomLogRepository.findCurrentUserLog(user.getId(),doctorRoomLogDto.getDepartmentId(),doctorRoomLogDto.getRoomId());
		log.info("Doctor room log call for updated {}",doctorRoomLogDto.getState());
		if(Objects.isNull(doctorRoomLog)) { 
			doctorRoomLog = new DoctorRoomLog();
			doctorRoomLog.setDepartmentId(doctorRoomLogDto.getDepartmentId());
			doctorRoomLog.setRoomId(doctorRoomLogDto.getRoomId());
			doctorRoomLog.setUserId(user.getId());
			doctorRoomLog.setFullName(user.getName());
			doctorRoomLog.setStatus(1);
		}
		doctorRoomLog.setState(DoctorRoomStatus.parse(doctorRoomLogDto.getState()));		
		return doctorRoomLogRepository.save(doctorRoomLog);
				
	}
	
	public DoctorRoomLog findById(BigInteger id) {
		return doctorRoomLogRepository
			.findById(id)
			.orElseThrow(() -> new NotFoundException(
				String.format("Not found with id [%s]", id)));
	}
	
}
