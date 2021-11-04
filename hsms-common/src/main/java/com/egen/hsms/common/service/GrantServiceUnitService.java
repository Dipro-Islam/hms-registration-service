package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.GrantServiceUnitDto;
import com.egen.hsms.common.entity.*;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.proxy.AdminServiceProxy;
import com.egen.hsms.common.repository.GrantServiceUnitRepository;
import com.egen.hsms.common.repository.DepartmentRepository;
import com.egen.hsms.common.repository.UserRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;
import javax.persistence.EntityManager;
import javax.transaction.Transactional;

@Service
@Transactional
public class GrantServiceUnitService {
	
	private static final Logger logger = LoggerFactory.getLogger(GrantServiceUnitService.class);

    private final EntityManager entityManager;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final GrantServiceUnitRepository grantServiceUnitRepository;
    

    @Autowired
    public GrantServiceUnitService(EntityManager entityManager,
                                   UserRepository userRepository,
                                   DepartmentRepository departmentRepository,
                                   GrantServiceUnitRepository grantServiceUnitRepository) {
        this.entityManager = entityManager;
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
        this.grantServiceUnitRepository = grantServiceUnitRepository;
    }


    public GrantServiceUnit createGrantServiceUnit(GrantServiceUnitDto grantServiceUnitDto) {

        GrantServiceUnit grantServiceUnit = new ModelMapper().map(grantServiceUnitDto, GrantServiceUnit.class);
        User user = null; Department department = null;
        if (Objects.nonNull(grantServiceUnitDto.getUserId())) {
            Long userId = grantServiceUnitDto.getUserId();
            user = userRepository.findById(userId).orElseThrow(()->new NotFoundException(String
                    .format("User not found with id [%s]", userId)));
            grantServiceUnit.setUser(user);
            grantServiceUnit.setUsername(user.getUsername());
        }

        if (Objects.nonNull(grantServiceUnitDto.getDepartmentId())) {
            Long serviceUnitId = grantServiceUnitDto.getDepartmentId();
            Optional<Department> serviceUnitOptional = departmentRepository.findById(serviceUnitId);
            if (!serviceUnitOptional.isPresent()) {
                throw new NotFoundException(String
                        .format("Service unit not found with id [%s]", serviceUnitId));
            }
            department = serviceUnitOptional.get();
            grantServiceUnit.setServiceUnitName(serviceUnitOptional.get().getDepartmentName());
            
        }
        Optional<GrantServiceUnit> item = grantServiceUnitRepository.findFirstByUserAndDepartment(user, department);
        if(item.isPresent()) {
        	return item.get();
        }
        return grantServiceUnitRepository.save(grantServiceUnit); 
        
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

    public GrantServiceUnit updateServiceUnit(Long id, GrantServiceUnitDto grantServiceUnitDto) throws Exception{

        GrantServiceUnit grantServiceUnit = grantServiceUnitRepository.findById(id).orElseThrow(()->new Exception("Not found"));
        if (Objects.nonNull(grantServiceUnitDto.getUserId())) {
            Optional<User> userOptional = userRepository.findById(grantServiceUnitDto.getUserId());
            if (!userOptional.isPresent()) {
                throw new NotFoundException(String
                        .format("User not found with id [%s]", grantServiceUnitDto.getUserId()));
            }
            grantServiceUnit.setUser(userOptional.get());
            grantServiceUnitDto.setUsername(userOptional.get().getUsername());
        }

        if (Objects.nonNull(grantServiceUnitDto.getDepartmentId())) {
            Optional<Department> serviceUnitOptional = departmentRepository.findById(grantServiceUnitDto.getDepartmentId());
            if (!serviceUnitOptional.isPresent()) {
                throw new NotFoundException(String
                        .format("Service unit not found with id [%s]", grantServiceUnitDto.getDepartmentId()));
            }
            grantServiceUnit.setDepartment(serviceUnitOptional.get());
            grantServiceUnitDto.setServiceUnitName(serviceUnitOptional.get().getDepartmentName());
        }
        
        grantServiceUnit.setDefaultInd(grantServiceUnitDto.getDefaultInd() != null ?
                    grantServiceUnitDto.getDefaultInd() : null);
        grantServiceUnit.setSampleReceiveInd(grantServiceUnitDto.getSampleReceiveInd() != null ?
                    grantServiceUnitDto.getDefaultInd() : null);
        grantServiceUnit.setSaveInd(grantServiceUnitDto.getSaveInd() != null ?
                    grantServiceUnitDto.getSaveInd() : null);
        grantServiceUnit.setVerifyInd(grantServiceUnitDto.getVerifyInd() != null ?
                    grantServiceUnitDto.getVerifyInd() : null);
        grantServiceUnit.setFinalizeInd(grantServiceUnitDto.getFinalizeInd() != null ?
                    grantServiceUnitDto.getFinalizeInd() : null);
        grantServiceUnit.setPreviewInd(grantServiceUnitDto.getPreviewInd() != null ?
                    grantServiceUnitDto.getFinalizeInd() : null);
        grantServiceUnit.setPrintFinalInd(grantServiceUnitDto.getPrintFinalInd() != null ?
                    grantServiceUnitDto.getPrintFinalInd() : null);
        grantServiceUnit.setResultEditInd(grantServiceUnitDto.getResultEditInd() != null ?
                    grantServiceUnitDto.getResultEditInd() : null);
        grantServiceUnit.setAllSuInd(grantServiceUnitDto.getAllSuInd() != null ?
                    grantServiceUnitDto.getAllSuInd() : null);
        grantServiceUnit.setUsername(grantServiceUnitDto.getUsername() !=null ?
                    grantServiceUnitDto.getUsername() : null);
        grantServiceUnit.setServiceUnitName(grantServiceUnitDto.getServiceUnitName() != null ?
                    grantServiceUnitDto.getServiceUnitName() : null);

        return grantServiceUnitRepository.save(grantServiceUnit);
 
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

    public Page<GrantServiceUnit> getAllGrantServiceUnit(String searchTerm, int page, int size) {

        final QGrantServiceUnit userDepartment = QGrantServiceUnit.grantServiceUnit;
        BooleanBuilder whereCondition = new BooleanBuilder();

        userDepartment.status.eq(1);
        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(userDepartment.user.username.containsIgnoreCase(searchTerm));
            whereCondition.or(userDepartment.user.email.containsIgnoreCase(searchTerm));
            whereCondition.or(userDepartment.department.departmentName.containsIgnoreCase(searchTerm));
            whereCondition.or(userDepartment.department.departmentUid.containsIgnoreCase(searchTerm));
        }

        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<GrantServiceUnit> query = new JPAQuery<>(entityManager);
        query.from(userDepartment)
                .orderBy(userDepartment.user.email.asc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        return new PageImpl<>(query.fetch(), pageable, query.fetchCount()) ;
    }


    public List<GrantServiceUnitDto> getAllServiceUnitByUserId(Long userId) {
        return grantServiceUnitRepository
                .findAllByUserIdAndStatus(userId, 1).stream()
                .map(gsu -> new ModelMapper().map(gsu, GrantServiceUnitDto.class))
                .collect(Collectors.toList());
    }
}
