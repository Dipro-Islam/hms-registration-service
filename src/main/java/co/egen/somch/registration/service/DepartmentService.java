package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.repository.DepartmentRepository;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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

    public Department createNewDepartment(DepartmentDto departmentDto) {
        Department department = new ModelMapper().map(departmentDto, Department.class);
        department.setId(departmentDto.getId());
        return departmentRepository.save(department);
    }

    public DepartmentDto getDepartmentById(String id) {
        Optional<Department> departmentOptional = departmentRepository.findById(id);
        if(!departmentOptional.isPresent()) {
            throw new NotFoundException(String.format("Department not found with id [%s]", id));
        }
        return departmentOptional.map(unit -> new ModelMapper().map(unit, DepartmentDto.class))
                .orElse(new DepartmentDto());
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
            deptUpdate.setEnabled(departmentDto.getStatus());
            ref.updatedDepartment = departmentRepository.save(deptUpdate);
        });
        return ref.updatedDepartment;
    }
    
    public void deleteDepartment(String id) {
        Optional<Department> departmentOptional = departmentRepository.findById(id);
        if (departmentOptional.isEmpty()) {
            throw new NotFoundException(String.format("Department not found with id [%s]", id));
        }
        departmentRepository.deleteById(id);
    }


    public void changeDepartmentStatus(String id) {
        Optional<Department> departmentOptional = departmentRepository.findById(id);
        if (departmentOptional.isEmpty()) {
            throw new NotFoundException(String.format("department not found with id [%s]", id));
        }
        departmentOptional.ifPresent(d-> {
            d.setEnabled(true);
            departmentRepository.save(d);
        });
    }

    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    public List<DepartmentDto> getAllActiveDepartment() {
        return departmentRepository.findAll().stream()
                .filter(o-> o.getEnabled().equals(true))
                .map(unit -> new ModelMapper().map(unit, DepartmentDto.class))
                .collect(Collectors.toList());
    }
    public List<DepartmentDto> getDepartmentList() {
        return departmentRepository.findAll().stream()
                .map(unit -> new ModelMapper().map(unit, DepartmentDto.class))
                .collect(Collectors.toList());
    }

    public Page<Department> getDepartmentList(String searchTerm, Integer page, Integer size) {
        /*final QDepartment department = QDepartment.department;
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
        return new PageImpl<>(query.fetch(), pageable, query.fetchCount()) ;*/
        return null;
    }
}
