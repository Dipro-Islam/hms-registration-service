package co.egen.somch.registration.service;

import co.egen.somch.common.dto.CurrentEmployeeDto;
import co.egen.somch.common.dto.registration_service.DoctorRoomLogDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.registration.entity.DoctorRoomLog;
import co.egen.somch.registration.entity.Room;
import co.egen.somch.registration.repository.DepartmentRepository;
import co.egen.somch.registration.repository.DoctorRoomLogRepository;
import co.egen.somch.registration.repository.RoomRepository;
import co.egen.somch.registration.repository.PatientAccountRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class DoctorRoomLogService {
	
	private final CurrentEmployeeProvider currentEmployeeProvider;
	private final DoctorRoomLogRepository doctorRoomLogRepository;
	private final PatientAccountRepository patientAccountRepository;
	private final DepartmentRepository departmentRepository;
	private final RoomRepository roomRepository;
	
	@Autowired
	public DoctorRoomLogService(
		CurrentEmployeeProvider currentEmployeeProvider,
		DepartmentRepository departmentRepository,
		PatientAccountRepository patientAccountRepository,
		RoomRepository roomRepository,
		DoctorRoomLogRepository doctorRoomLogRepository) {
		this.currentEmployeeProvider = currentEmployeeProvider;
		this.patientAccountRepository = patientAccountRepository;
		this.roomRepository = roomRepository;
		this.doctorRoomLogRepository = doctorRoomLogRepository;
		this.departmentRepository = departmentRepository;
	}
	
	public DoctorRoomLog save(DoctorRoomLogDto doctorRoomLogDto) throws Exception{
		CurrentEmployeeDto currentEmployeeDto = currentEmployeeProvider.getCurrentEmployee();
		Room room = roomRepository.findById(doctorRoomLogDto.getRoomId())
			.orElseThrow(()->new RuntimeException("Room Id not found"));
		if(!currentEmployeeDto.getRoomIdList().contains(room.getId())) {
			throw new Exception("Not Permit");
		}
		return doctorRoomLogRepository.save(null);

	}
	
	public DoctorRoomLog findById(String id) {
		return doctorRoomLogRepository
			.findById(id)
			.orElseThrow(() -> new NotFoundException(
				String.format("Not found with id [%s]", id)));
	}
	
	public DoctorRoomLog findByRoomId(String roomId) {
		/*CurrentUser currentEmployeeDto = currentEmployeeProvider.getCurrentUser();
		PatientAccount user = userRepository.findByKeycloakUserId(currentEmployeeDto.getUserId())
			.orElseThrow(()->new RuntimeException("Sever error no user session"));
		return doctorRoomLogRepository.findByUserIdAndRoomId(user.getId(), roomId)
			.orElseThrow(()->new RuntimeException("Room Id not found"));*/
		return null;

	}
	
}
