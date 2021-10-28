package com.egen.hsms.registration.service;

import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.registration.dto.DoctorRoomLogDto;
import com.egen.hsms.registration.entity.DoctorRoomLog;
import com.egen.hsms.registration.entity.DoctorRoomLogConstant;
import com.egen.hsms.registration.entity.Registration;
import com.egen.hsms.registration.repository.DoctorRoomLogRepository;
import com.egen.hsms.security.model.CurrentUserProvider;
import com.egen.hsms.utill.common.ObjectUtils;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.math.BigInteger;
import java.util.Date;
import java.util.Objects;

@Service
@Slf4j
public class DoctorRoomLogService {
	
	private final EntityManager entityManager;
	private final CurrentUserProvider currentUserProvider;
	private final DoctorRoomLogRepository doctorRoomLogRepository;
	
	@Autowired
	public DoctorRoomLogService(EntityManager entityManager,
	                            CurrentUserProvider currentUserProvider,
	                            DoctorRoomLogRepository doctorRoomLogRepository) {
		this.entityManager = entityManager;
		this.currentUserProvider = currentUserProvider;
		this.doctorRoomLogRepository = doctorRoomLogRepository;
	}
	
	public DoctorRoomLog save(DoctorRoomLogDto doctorRoomLogDto) {
		DoctorRoomLog doctorRoomLog = new ModelMapper().map(doctorRoomLogDto, DoctorRoomLog.class);
		if(Objects.equals(DoctorRoomLogConstant.Pause,doctorRoomLogDto.getState())){
			return doctorRoomLogRepository.save(doctorRoomLog);
		}
		if(Objects.equals(DoctorRoomLogConstant.Resume,doctorRoomLogDto.getState())){
			return doctorRoomLogRepository.save(doctorRoomLog);
		}
		throw new RuntimeException("error");
		
	}
	
	public DoctorRoomLog findById(BigInteger id) {
		return doctorRoomLogRepository
			.findById(id)
			.orElseThrow(() -> new NotFoundException(
				String.format("Not found with id [%s]", id)));
	}
	
}
