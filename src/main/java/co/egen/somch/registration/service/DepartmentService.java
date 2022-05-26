package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.controller.request_dto.DepartmentSearchDto;
import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.dto.EmployeeDepartmentDto;
import co.egen.somch.registration.dto.projection.QEmployeeRoomProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.enums.EmployeeTypeEnum;
import co.egen.somch.registration.repository.DepartmentRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.DepartmentPredicateService;
import co.egen.somch.registration.service.transform.DepartmentTransformService;
import co.egen.somch.registration.service.transform.LookupDetailTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.collection.spi.PersistentCollection;
import org.modelmapper.Condition;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.modelmapper.spi.MappingContext;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@Slf4j
@RequiredArgsConstructor
public class DepartmentService {
    
    private final EntityManager entityManager;
    private final DepartmentRepository departmentRepository;
    private final EntityValidationService entityValidationService;
    private final ModelMapper modelMapper2;
    
    public DepartmentDto saveDepartment(DepartmentDto departmentDto) {
        System.out.println(departmentDto);
        Department department = DepartmentTransformService.mapDepartment(new Department(), departmentDto);
        Department savedDepartment = departmentRepository.save(department);
        return DepartmentTransformService.mapDepartmentDto(savedDepartment, new DepartmentDto());
    }
    
    public DepartmentDto updateDepartment(String id, DepartmentDto departmentDto) {
        
        if (Objects.equals(departmentDto.getDepartmentParentId(), id)) {
            throw new IllegalStateException("Same Department cannot be parent !!!!");
        }
        
        Department department = entityValidationService.validateDepartment(id);
        department.setName(departmentDto.getName());
        if (departmentDto.getDepartmentParentId() != null) {
            department.setDepartmentParent(entityValidationService
                                               .validateDepartment(departmentDto.getDepartmentParentId()));
        }
        department.setReportHeader(departmentDto.getReportHeader());
        department.setDepartmentHead(departmentDto.getDepartmentHead());
        department.setClinical(departmentDto.getClinical());
        department.setDental(departmentDto.getDental());
        department.setMedical(departmentDto.getMedical());
        department.setIpd(departmentDto.getIpd());
        department.setPathology(departmentDto.getPathology());
        department.setRadiology(departmentDto.getRadiology());
        department.setDefaultInd(departmentDto.getDefaultInd());
        department.setCashPoint(departmentDto.getCashPoint());
        department.setEye(departmentDto.getEye());
        department.setDispensary(departmentDto.getDispensary());
        department.setCentralStore(departmentDto.getCentralStore());
        department.setPrescriptionStore(departmentDto.getPrescriptionStore());
        department.setRequisitionTo(departmentDto.getRequisitionTo());
        department = departmentRepository.save(department);
        
        return DepartmentTransformService.mapDepartmentDto(department, new DepartmentDto());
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
        if (departmentOptional.isEmpty()) {
            throw new NotFoundException(String.format("Department not found with id [%s]", id));
        }
        return departmentOptional.map(d -> DepartmentTransformService.mapDepartmentDto(d, new DepartmentDto()))
            .orElse(new DepartmentDto());
    }
    
    public Page<DepartmentDto> searchDepartment(DepartmentSearchDto departmentSearchDto) {
        
        final QDepartment dept = QDepartment.department;
        final QDepartment parentDept = new QDepartment("parentDept");
        final JPAQuery<Department> query = new JPAQuery<>(entityManager);
        
        Predicate predicate = DepartmentPredicateService.departmentSearch(departmentSearchDto);
        Pageable pageable = PageRequest.of(departmentSearchDto.getPage(), departmentSearchDto.getSize(),
                                           Sort.by("createdDate").descending());
        
        var departmentList = query.from(dept)
            .leftJoin(dept.departmentParent, parentDept)
            .where(predicate)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset())
            .orderBy(dept.createdDate.desc())
            .fetch();
        
        var resultList = departmentList
            .stream()
            .map(d -> {
                var itm = DepartmentTransformService.mapDepartmentDto(d, new DepartmentDto());
                if (Objects.nonNull(itm.getDepartmentParentId())) {
                    itm.setDepartmentParent(DepartmentTransformService
                                                .mapDepartmentDto(entityValidationService
                                                                      .validateDepartment(itm.getDepartmentParentId()), new DepartmentDto()));
                }
                return itm;
            })
            .collect(Collectors.toList());
        
        return new PageImpl<>(resultList, pageable, query.fetchCount());
    }
    
    public Page<DepartmentDto> getAllDepartmentPage(DepartmentSearchDto departmentSearchDto) {
        Predicate predicate = DepartmentPredicateService.departmentSearch(departmentSearchDto);
        
        
        var resultList = StreamSupport.stream(
                departmentRepository.findAll(predicate).spliterator(), false
            )
            .map(d -> {
                var itm = DepartmentTransformService.mapDepartmentDto(d, new DepartmentDto());
                if (Objects.nonNull(itm.getDepartmentParentId())) {
                    itm.setDepartmentParent(DepartmentTransformService
                                                .mapDepartmentDto(entityValidationService
                                                                      .validateDepartment(itm.getDepartmentParentId()), new DepartmentDto()));
                }
                return itm;
            }).sorted(Comparator.comparing(DepartmentDto::getName))
            .collect(Collectors.toList());
        
        return new PageImpl<>(resultList);
    }
    
    public List<DepartmentDto> getDepartmentListByEmployeeIdAndType(String employeeId, String employeeType) {
        entityValidationService.validateEmployeeByIdAndType(employeeId, employeeType);
        final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
        final QDepartment d = QDepartment.department;
        final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);
        
        //todo wrong query
        return query.from(ed)
            .leftJoin(ed.department, d)
            .where(
                ed.enabled.eq(true)
                    .and(ed.employeeId.eq(employeeId))
                    .and(ed.employee.employeeTypeEnumKey.eq(EmployeeTypeEnum.valueOf(employeeType)))
            )
            .fetch()
            .stream()
            .map(edp -> {
                var departmentDto = new DepartmentDto();
                BeanUtils.copyProperties(edp.getDepartment(), departmentDto);
                return departmentDto;
            }).collect(Collectors.toList());
    }
    
    
    
    public List<DepartmentDto> getDepartmentTest2() {
        
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.getConfiguration().setAmbiguityIgnored(true);
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
        modelMapper.getConfiguration().setPropertyCondition(new Condition<Object, Object>() {
            public boolean applies(MappingContext<Object, Object> context) {
                return !(context.getSource() instanceof PersistentCollection);
            }
        });
        modelMapper.getConfiguration().setPreferNestedProperties(false);
        
        try {
            final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
            final QDepartment d = QDepartment.department;
            final JPAQuery<Department> query = new JPAQuery<>(entityManager);
            
            List<Department> departmentList= query.from(d)
                .leftJoin(d.employeeDepartmentList, ed)
                .fetch();
            
            return departmentList.stream().map(e-> modelMapper.map(e,DepartmentDto.class)).collect(Collectors.toList());
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("");
        }
    }
    
    public List<EmployeeDepartmentDto> getEmployeeDepartmentTest3() {
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.getConfiguration().setAmbiguityIgnored(true);
        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
        modelMapper.getConfiguration().setPropertyCondition(new Condition<Object, Object>() {
            public boolean applies(MappingContext<Object, Object> context) {
                return !(context.getSource() instanceof PersistentCollection);
            }
        });
        modelMapper.getConfiguration().setPreferNestedProperties(false);
        try {
            final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
            final QDepartment d = QDepartment.department;
            final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);
            
            List<EmployeeDepartment> employeeDepartmentList = query.from(ed).leftJoin(ed.department, d).fetch();
            
            return employeeDepartmentList.stream().map(e -> modelMapper.map(e, EmployeeDepartmentDto.class)).collect(Collectors.toList());
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("");
        }
    }
}
