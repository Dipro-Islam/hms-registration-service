package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.GrantServiceUnitDto;
import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.entity.GrantServiceUnit;
import com.egen.hsms.common.entity.User;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.model.UserAttribute;
import com.egen.hsms.common.proxy.AdminServiceProxy;
import com.egen.hsms.common.repository.GrantServiceUnitRepository;
import com.egen.hsms.common.repository.DepartmentRepository;
import com.egen.hsms.common.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

@Service
@Transactional
public class GrantServiceUnitService {
	
	private static final Logger logger = LoggerFactory.getLogger(GrantServiceUnitService.class);

    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final GrantServiceUnitRepository grantServiceUnitRepository;
    private final AdminServiceProxy adminServiceProxy;

    @Autowired
    public GrantServiceUnitService(UserRepository userRepository,
                                   DepartmentRepository departmentRepository,
                                   GrantServiceUnitRepository grantServiceUnitRepository,
                                   AdminServiceProxy adminServiceProxy) {
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
        this.grantServiceUnitRepository = grantServiceUnitRepository;
        this.adminServiceProxy = adminServiceProxy;
    }


    public Long createGrantServiceUnit(GrantServiceUnitDto grantServiceUnitDto) {

        GrantServiceUnit grantServiceUnit = new ModelMapper().map(grantServiceUnitDto, GrantServiceUnit.class);
        User user = null;
        if (Objects.nonNull(grantServiceUnitDto.getUserId())) {
            Long userId = grantServiceUnitDto.getUserId();
            Optional<User> userOptional = userRepository.findById(userId);
            if (!userOptional.isPresent()) {
                throw new NotFoundException(String
                        .format("User not found with id [%s]", userId));
            }
            user = userOptional.get();
            grantServiceUnit.setUsername(user.getUsername());
        }

        if (Objects.nonNull(grantServiceUnitDto.getServiceUnitId())) {
            Long serviceUnitId = grantServiceUnitDto.getServiceUnitId();
            Optional<Department> serviceUnitOptional = departmentRepository.findById(serviceUnitId);
            if (!serviceUnitOptional.isPresent()) {
                throw new NotFoundException(String
                        .format("Service unit not found with id [%s]", serviceUnitId));
            }
            grantServiceUnit.setServiceUnitName(serviceUnitOptional.get().getDepartmentName());
            
        }

        grantServiceUnitRepository.save(grantServiceUnit); 
        this.updateUserAttribute(user);//TODO need to track event
        return grantServiceUnit.getId();
        
    }
    
    @SuppressWarnings({ "unchecked", "rawtypes" })
	private void updateUserAttribute(User user) {
    	
    	Set<String> units = grantServiceUnitRepository.findAllByUserIdAndStatus(user.getId(), 1)
    													.stream().distinct().map(mapper->mapper.getServiceUnitName().trim())
    													.collect(Collectors.toSet());;
    	UserAttribute attr = new UserAttribute();
    	attr.setEmailAddress(user.getEmail());
    	attr.setKeycloakUserId(user.getKeycloakUserId());
    	attr.setServiceUnit(units);
    	ResponseEntity<Object> response = adminServiceProxy.updateUserInof(attr);
    	LinkedHashMap<String, Object> apires = (LinkedHashMap) response.getBody();
    	logger.info("User information update for id {}", apires.get(ApiResponseEntityFactory.MESSAGE));
    }

    public GrantServiceUnitDto getGrantServiceUnitById(Long id) {

        Optional<GrantServiceUnit> grantServiceUnitOptional = grantServiceUnitRepository.findById(id);
        if (!grantServiceUnitOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Grant service unit not found with id [%s]", id));
        }
        return grantServiceUnitOptional.map(gsu -> new ModelMapper()
                        .map(gsu, GrantServiceUnitDto.class))
                .orElse(new GrantServiceUnitDto());
    }

    public void updateServiceUnit(Long id, GrantServiceUnitDto grantServiceUnitDto) {

        Optional<GrantServiceUnit> grantServiceUnitOptional = grantServiceUnitRepository.findById(id);
        User user = null;
        if (Objects.nonNull(grantServiceUnitDto.getUserId())) {
            Long userId = grantServiceUnitDto.getUserId();
            Optional<User> userOptional = userRepository.findById(userId);
            if (!userOptional.isPresent()) {
                throw new NotFoundException(String
                        .format("User not found with id [%s]", userId));
            }
            grantServiceUnitDto.setUsername(userOptional.get().getUsername());
        }

        if (Objects.nonNull(grantServiceUnitDto.getUserId())) {
            Long userId = grantServiceUnitDto.getUserId();
            user = userRepository.findById(userId)
                    .orElseThrow(() -> new NotFoundException(String
                            .format("User not found with id [%s]", userId)));
        }

        if (Objects.nonNull(grantServiceUnitDto.getServiceUnitId())) {
            Long serviceUnitId = grantServiceUnitDto.getServiceUnitId();
            Optional<Department> serviceUnitOptional = departmentRepository.findById(serviceUnitId);
            if (!serviceUnitOptional.isPresent()) {
                throw new NotFoundException(String
                        .format("Service unit not found with id [%s]", serviceUnitId));
            }
            grantServiceUnitDto.setServiceUnitName(serviceUnitOptional.get().getDepartmentName());
        }
        

        grantServiceUnitOptional.ifPresent(gsu -> {
            gsu.setUserId(grantServiceUnitDto.getUserId() != null ?
                    grantServiceUnitDto.getUserId() : null);
            gsu.setServiceUnitId(grantServiceUnitDto.getServiceUnitId() != null ?
                    grantServiceUnitDto.getServiceUnitId() : null);
            gsu.setDefaultInd(grantServiceUnitDto.getDefaultInd() != null ?
                    grantServiceUnitDto.getDefaultInd() : null);
            gsu.setSampleReceiveInd(grantServiceUnitDto.getSampleReceiveInd() != null ?
                    grantServiceUnitDto.getDefaultInd() : null);
            gsu.setSaveInd(grantServiceUnitDto.getSaveInd() != null ?
                    grantServiceUnitDto.getSaveInd() : null);
            gsu.setVerifyInd(grantServiceUnitDto.getVerifyInd() != null ?
                    grantServiceUnitDto.getVerifyInd() : null);
            gsu.setFinalizeInd(grantServiceUnitDto.getFinalizeInd() != null ?
                    grantServiceUnitDto.getFinalizeInd() : null);
            gsu.setPreviewInd(grantServiceUnitDto.getPreviewInd() != null ?
                    grantServiceUnitDto.getFinalizeInd() : null);
            gsu.setPrintFinalInd(grantServiceUnitDto.getPrintFinalInd() != null ?
                    grantServiceUnitDto.getPrintFinalInd() : null);
            gsu.setResultEditInd(grantServiceUnitDto.getResultEditInd() != null ?
                    grantServiceUnitDto.getResultEditInd() : null);
            gsu.setAllSuInd(grantServiceUnitDto.getAllSuInd() != null ?
                    grantServiceUnitDto.getAllSuInd() : null);
            gsu.setUsername(grantServiceUnitDto.getUsername() !=null ?
                    grantServiceUnitDto.getUsername() : null);
            gsu.setServiceUnitName(grantServiceUnitDto.getServiceUnitName() != null ?
                    grantServiceUnitDto.getServiceUnitName() : null);

            grantServiceUnitRepository.save(gsu);

        });
        
        this.updateUserAttribute(user);
    }

    public void changeGrantServiceUnitStatus(Long id) {

        Optional<GrantServiceUnit> grantServiceUnitOptional = grantServiceUnitRepository.findById(id);
        if (!grantServiceUnitOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Grant service unit not found with id [%s]", id));
        }
        grantServiceUnitOptional.ifPresent(grantServiceUnit -> {
            grantServiceUnit.setStatus(0);
            grantServiceUnitRepository.save(grantServiceUnit);
        });
    }

    public List<GrantServiceUnitDto> getAllGrantServiceUnit() {

        return grantServiceUnitRepository.findAllByStatus(1).stream()
                .map(gsu -> new ModelMapper().map(gsu, GrantServiceUnitDto.class))
                .collect(Collectors.toList());
    }

    public Page<GrantServiceUnit> getAllGrantServiceUnit(int page, int size) {
        logger.info("Getting grant user service unit pageable list page {}, size {}", page, size);
        PageRequest pageRequest = PageRequest.of(page,size);
        return grantServiceUnitRepository.findAllByStatus(1, pageRequest);
    }


    public List<GrantServiceUnitDto> getAllServiceUnitByUserId(Long userId) {
        return grantServiceUnitRepository
                .findAllByUserIdAndStatus(userId, 1).stream()
                .map(gsu -> new ModelMapper().map(gsu, GrantServiceUnitDto.class))
                .collect(Collectors.toList());
    }
}
