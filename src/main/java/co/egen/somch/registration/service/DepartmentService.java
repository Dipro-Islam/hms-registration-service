package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.QDepartment;
import co.egen.somch.registration.repository.DepartmentRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class DepartmentService {
    
    private final EntityManager entityManager;
    private final DepartmentRepository departmentRepository;

    @Autowired
    public DepartmentService(EntityManager entityManager,
                             DepartmentRepository departmentRepository) {
        this.entityManager = entityManager;
        this.departmentRepository = departmentRepository;
    }

    public DepartmentDto saveDepartment(DepartmentDto departmentDto) {
        Department department = new ModelMapper().map(departmentDto, Department.class);
        department.setId(departmentDto.getId());
        Department department2 = departmentRepository.save(department);
        return getDepartmentDto(department2);
    }
    
    public Department updateDepartment(String id, DepartmentDto departmentDto) {
        Optional<Department> departmentOptional = departmentRepository.findById(id);
        if(departmentOptional.isEmpty()) {
            throw new NotFoundException(String.format("Department not found with id [%s]", id));
        }
        var ref = new Object() {
            Department updatedDepartment;
        };
        departmentOptional.ifPresent(deptUpdate -> {
            deptUpdate.setDepartmentParentId(Optional.ofNullable(departmentDto.getDepartmentParentId()).orElse(null));
            deptUpdate.setName(departmentDto.getName());
            deptUpdate.setEnabled(departmentDto.getEnabled());
            ref.updatedDepartment = departmentRepository.save(deptUpdate);
        });
        return ref.updatedDepartment;
    }
    
    public void disableDepartment(String id) {
        Optional<Department> departmentOptional = departmentRepository.findById(id);
        if (departmentOptional.isEmpty()) {
            throw new NotFoundException(String.format("Department not found with id [%s]", id));
        }
        departmentOptional.ifPresent(department -> {
            department.setEnabled(false);
            departmentRepository.save(department);
        });
    }
    
    public DepartmentDto getDepartmentById(String id) {
        Optional<Department> departmentOptional = departmentRepository.findById(id);
        if(!departmentOptional.isPresent()) {
            throw new NotFoundException(String.format("Department not found with id [%s]", id));
        }
        return departmentOptional.map(unit -> new ModelMapper().map(unit, DepartmentDto.class))
            .orElse(new DepartmentDto());
    }
    
    public List<Department> getAllDepartmentList() {
        return departmentRepository.findAll();
    }

    public Page<Department> getDepartmentPage(String searchTerm, Integer page, Integer size) {
        final QDepartment department = QDepartment.department;
        BooleanBuilder whereCondition = new BooleanBuilder();
        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(department.name.containsIgnoreCase(searchTerm));
        }
        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<Department> query = new JPAQuery<>(entityManager);
        query.from(department)
                .orderBy(department.name.asc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());
        return new PageImpl<>(query.fetch(), pageable, query.fetchCount()) ;
    }
    
    public DepartmentDto getDepartmentDto(Department department){
        return new DepartmentDto()
            .setId(department.getId())
            .setDepartmentParentId(department.getDepartmentParentId())
            .setEnabled(department.getEnabled());
    }
    
    public Department getDepartment(DepartmentDto departmentDto){
        return new Department()
            .setId(departmentDto.getId())
            .setDepartmentParentId(departmentDto.getDepartmentParentId());
    }
}
