package com.egen.hsms.registration.service;


import java.math.BigInteger;
import java.util.Objects;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.egen.hsms.common.dto.DoctorRoomStatus;
import com.egen.hsms.common.entity.DoctorVisitLog;
import com.egen.hsms.common.entity.Room;
import com.egen.hsms.common.entity.User;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.DepartmentRepository;
import com.egen.hsms.common.repository.RoomRepository;
import com.egen.hsms.common.repository.UserRepository;
import com.egen.hsms.registration.dto.DoctorRoomLogDto;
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
	private final  DepartmentRepository departmentRepository;
	private final RoomRepository roomRepository;
	
	@Autowired
	public DoctorRoomLogService(CurrentUserProvider currentUserProvider,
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
	
	
	public DoctorVisitLog save(DoctorRoomLogDto doctorRoomLogDto) throws Exception{
		
		CurrentUser currentUser = currentUserProvider.getCurrentUser();
		Room room = roomRepository.findById(doctorRoomLogDto.getRoomId())
			.orElseThrow(()->new RuntimeException("Room Id not found"));
		if(!currentUser.getRooms().contains(room.getRoomUid())) {
			throw new Exception("Not Permit");
		}
		User user = userRepository.findByKeycloakUserId(currentUser.getUserId())
			.orElseThrow(()->new RuntimeException("Sever error no user session"));
		DoctorVisitLog doctorRoomLog = doctorRoomLogRepository
			.findCurrentUserLog(user.getId(),doctorRoomLogDto.getDepartmentId(),doctorRoomLogDto.getRoomId());
		log.info("Doctor room log call for updated {}",doctorRoomLogDto.getState());
		if(Objects.isNull(doctorRoomLog)) { 
			doctorRoomLog = new DoctorVisitLog();
			doctorRoomLog.setDepartment(departmentRepository.findById(doctorRoomLogDto.getDepartmentId())
				                            .orElseThrow(()->new Exception("Department not found")));
			doctorRoomLog.setRoom(room);
			doctorRoomLog.setUser(user);
			doctorRoomLog.setFullName(user.getName());
			doctorRoomLog.setStatus(1);
		}
		doctorRoomLog.setState(DoctorRoomStatus.parse(doctorRoomLogDto.getState()));		
		return doctorRoomLogRepository.save(doctorRoomLog);
				
	}
	
	public DoctorVisitLog findById(BigInteger id) {
		return doctorRoomLogRepository
			.findById(id)
			.orElseThrow(() -> new NotFoundException(
				String.format("Not found with id [%s]", id)));
	}
	
	public DoctorVisitLog findByRoomId(Long roomId) {
		CurrentUser currentUser = currentUserProvider.getCurrentUser();
		User user = userRepository.findByKeycloakUserId(currentUser.getUserId())
			.orElseThrow(()->new RuntimeException("Sever error no user session"));
		return doctorRoomLogRepository.findByUserIdAndRoomId(user.getId(), roomId)
			.orElseThrow(()->new RuntimeException("Room Id not found"));

	}
	
	
	
}
