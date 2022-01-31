package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.dto.search.SearchDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.QDepartment;
import co.egen.somch.registration.factory.PredicateFactory;
import co.egen.somch.registration.repository.DepartmentRepository;
import co.egen.somch.registration.service.transform.DepartmentTransformService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@AllArgsConstructor
public class DepartmentService {
    
    private final DepartmentRepository departmentRepository;

    public DepartmentDto saveDepartment(DepartmentDto departmentDto) {
        Department department = DepartmentTransformService.getDepartment(departmentDto);
        department.setId(departmentDto.getId());
        Department department2 = departmentRepository.save(department);
        return DepartmentTransformService.getDepartmentDto(department2);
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
        if(departmentOptional.isEmpty()) {
            throw new NotFoundException(String.format("Department not found with id [%s]", id));
        }
        return departmentOptional.map(unit -> new ModelMapper().map(unit, DepartmentDto.class))
            .orElse(new DepartmentDto());
    }
    

    public List<DepartmentDto> getAllDepartmentList() {
            return departmentRepository.findAll().stream()
                    .filter(o-> Objects.requireNonNullElse(o.getEnabled(), true))
                    .map(unit -> new ModelMapper().map(unit, DepartmentDto.class))
                    .collect(Collectors.toList());
    }

    public Page<DepartmentDto> searchDepartment(SearchDto searchDto) {

        Predicate predicate = PredicateFactory.departmentSearch(searchDto);

        Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(),
                Sort.by("name").ascending());

        var resultPageList = departmentRepository.findAll(predicate, pageable);

        var resultList = resultPageList.getContent().stream()
                .map(itm -> new ModelMapper().map(itm, DepartmentDto.class))
                .collect(Collectors.toList());

        return new PageImpl<>(resultList, pageable, resultPageList.getTotalElements());
    }

}
