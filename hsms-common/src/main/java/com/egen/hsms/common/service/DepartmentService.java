package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.DepartmentDto;
import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.entity.Lookup;
import com.egen.hsms.common.entity.QDepartment;
import com.egen.hsms.common.entity.QLookup;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.DepartmentRepository;
import com.egen.hsms.utill.common.ObjectUtils;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class DepartmentService {

    private static final Logger logger = LoggerFactory.getLogger(DepartmentService.class);

    private final EntityManager entityManager;
    private final DepartmentRepository departmentRepository;

    @Autowired
    public DepartmentService(EntityManager entityManager,
                             DepartmentRepository departmentRepository) {
        this.entityManager = entityManager;
        this.departmentRepository = departmentRepository;
    }

    public Department createNewDepartment(DepartmentDto departmentDto) {
        Department department = new ModelMapper().map(departmentDto, Department.class);
        department.setDepartmentUid(departmentDto.getDepartmentUid());
        return departmentRepository.save(department);
    }

    public DepartmentDto getDepartmentById(Long id) {

        Optional<Department> departmentOptional = departmentRepository.findById(id);

        if(!departmentOptional.isPresent()) {
            throw new NotFoundException(String.format("Department not found with id [%s]", id));
        }

        return departmentOptional.map(unit -> new ModelMapper().map(unit, DepartmentDto.class))
                .orElse(new DepartmentDto());
    }

    public void updateDepartment(Long id, DepartmentDto departmentDto) {

        Optional<Department> departmentOptional = departmentRepository.findById(id);

        if(!departmentOptional.isPresent()) {
            throw new NotFoundException(String.format("Department not found with id [%s]", id));
        }

        departmentOptional.ifPresent(suUpdate -> {
            suUpdate.setDepartmentParentId(Optional.ofNullable(departmentDto
                    .getDepartmentParentId()).orElse(null));
            suUpdate.setDepartmentName(departmentDto.getDepartmentName());
            suUpdate.setDepartmentUid(ObjectUtils.defaultIfNull(departmentDto.getDepartmentUid()));
            suUpdate.setReportHeader(Optional.ofNullable(departmentDto.getReportHeader()).orElse(null));
            suUpdate.setSuHod(Optional.ofNullable(departmentDto.getSuHod()).orElse(null));
            suUpdate.setClinicalSuInd(Optional.ofNullable(departmentDto.getClinicalSuInd()).orElse(null));
            suUpdate.setMedStoreInd(Optional.ofNullable(departmentDto.getMedStoreInd()).orElse(null));
            suUpdate.setRadiologyInd(Optional.ofNullable(departmentDto.getRadiologyInd()).orElse(null));
            suUpdate.setPathologyInd(Optional.ofNullable(departmentDto.getPathologyInd()).orElse(null));
            suUpdate.setIpdInd(Optional.ofNullable(departmentDto.getIpdInd()).orElse(null));
            suUpdate.setOtInd(Optional.ofNullable(departmentDto.getOtInd()).orElse(null));
            suUpdate.setDentalInd(Optional.ofNullable(departmentDto.getDentalInd()).orElse(null));
            suUpdate.setEyeInd(Optional.ofNullable(departmentDto.getEyeInd()).orElse(null));
            suUpdate.setInvStoreInd(Optional.ofNullable(departmentDto.getInvStoreInd()).orElse(null));
            suUpdate.setDefaultInd(Optional.ofNullable(departmentDto.getDefaultInd()).orElse(null));
            suUpdate.setCashPointInd(Optional.ofNullable(departmentDto.getCashPointInd()).orElse(null));
            suUpdate.setStatus(ObjectUtils.requireNonNullElse(departmentDto.getStatus(), 1));
            departmentRepository.save(suUpdate);
        });
    }


    public void deleteDepartment(Long id) {
        Optional<Department> departmentOptional = departmentRepository.findById(id);
        if (!departmentOptional.isPresent()) {
            throw new NotFoundException(String.format("Department not found with id [%s]", id));
        }
        departmentRepository.deleteById(id);
    }


    public void changeDepartmentStatus(Long id) {

        Optional<Department> departmentOptional = departmentRepository.findById(id);

        if (!departmentOptional.isPresent()) {
            throw new NotFoundException(String.format("department not found with id [%s]", id));
        }

        departmentOptional.ifPresent(unit-> {
            unit.setStatus(0);
            departmentRepository.save(unit);
        });
    }

    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    public List<DepartmentDto> getAllActiveDepartment() {
        return departmentRepository.findAll().stream()
                .filter(o-> o.getStatus() == 1)
                .map(unit -> new ModelMapper().map(unit, DepartmentDto.class))
                .collect(Collectors.toList());
    }

    public List<DepartmentDto> getDepartmentList() {
        return departmentRepository.findAll().stream()
                .map(unit -> new ModelMapper().map(unit, DepartmentDto.class))
                .collect(Collectors.toList());
    }

    public Page<Department> getServiceUnitList(String searchTerm, Integer page, Integer size) {

        final QDepartment department = QDepartment.department;
        BooleanBuilder whereCondition = new BooleanBuilder();

        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(department.departmentName.containsIgnoreCase(searchTerm));
            whereCondition.or(department.departmentUid.containsIgnoreCase(searchTerm));
        }

        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<Department> query = new JPAQuery<>(entityManager);
        query.from(department)
                .orderBy(department.departmentName.asc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        return new PageImpl<>(query.fetch(), pageable, query.fetchCount()) ;
    }
}
