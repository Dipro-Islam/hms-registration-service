package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeDepartmentDto;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.registration.controller.request_dto.EmployeeDepartmentSearchDto;
import co.egen.somch.registration.dto.projection.EmployeeDepartmentProjection;
import co.egen.somch.registration.dto.projection.QEmployeeDepartmentProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.EmployeeDepartmentRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.transform.EmployeeDepartmentTransformService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;
import java.util.List;

import static co.egen.somch.registration.service.predicate.EmployeeDepartmentPredicateService.employeeDepartmentSearch;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class EmployeeDepartmentService {
    
    private final EntityManager entityManager;
    private final EmployeeDepartmentRepository employeeDepartmentRepository;
    private final EntityValidationService entityValidationService;
    private final CurrentEmployeeProvider currentEmployeeProvider;
    
    public EmployeeDepartmentDto save(EmployeeDepartmentDto employeeDepartmentDto) {
        
        var employee = entityValidationService.validateEmployee(employeeDepartmentDto.getEmployeeId());
        var department = entityValidationService.validateDepartment(employeeDepartmentDto.getDepartmentId());
        
        EmployeeDepartment employeeDepartment = new EmployeeDepartment();
        employeeDepartment.setDepartment(department);
        employeeDepartment.setEmployee(employee);
        employeeDepartmentRepository.save(employeeDepartment);
        
        return EmployeeDepartmentTransformService
            .mapEmployeeDepartmentDto(employeeDepartment, new EmployeeDepartmentDto());
    }
    
    public EmployeeDepartmentDto update(String id, EmployeeDepartmentDto employeeDepartmentDto) {
        
        var employeeDepartment = entityValidationService
            .validateEmployeeDepartment(id);
        
        var employee = entityValidationService.validateEmployee(employeeDepartmentDto.getEmployeeId());
        var department = entityValidationService.validateDepartment(employeeDepartmentDto.getDepartmentId());
        
        employeeDepartment.setEmployee(employee);
        employeeDepartment.setDepartment(department);
        employeeDepartment = employeeDepartmentRepository.save(employeeDepartment);
        
        return EmployeeDepartmentTransformService
            .mapEmployeeDepartmentDto(employeeDepartment, new EmployeeDepartmentDto());
    }
    
    public void disableEmployeeDepartment(String id) {
        
        var employeeDepartment = entityValidationService
            .validateEmployeeDepartment(id);
        employeeDepartment.setEnabled(false);
        employeeDepartmentRepository.save(employeeDepartment);
    }
    
    public EmployeeDepartmentProjection getEmployeeDepartmentById(String id) {
        
        entityValidationService.validateEmployeeDepartment(id);
        
        final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
        final QDepartment d = QDepartment.department;
        final QEmployee e = QEmployee.employee;
        final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);
        
        return query.from(ed)
            .leftJoin(ed.employee, e)
            .leftJoin(ed.department, d)
            .where(ed.enabled.eq(true).and(ed.id.eq(id)))
            .select(new QEmployeeDepartmentProjection(ed.id, e.id, e.employeeId, e.emailPersonal,
                                                      e.contactNumber, e.fullName, e.firstName, e.lastName, e.fatherName,
                                                      e.motherName, d.id, d.name))
            .fetchFirst();
    }
    
    
    public Page<EmployeeDepartmentProjection> getAllEmployeeDepartmentPage(EmployeeDepartmentSearchDto employeeDepartmentSearchDto) {
        
        final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
        final QDepartment d = QDepartment.department;
        final QEmployee e = QEmployee.employee;
        
        Predicate predicate = employeeDepartmentSearch(employeeDepartmentSearchDto);
        
        Pageable pageable = PageRequest.of(employeeDepartmentSearchDto.getPage(), employeeDepartmentSearchDto.getSize());
        final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);
        
        List<EmployeeDepartmentProjection> employeeDepartmentProjectionList = query
            .select(new QEmployeeDepartmentProjection(ed.id, e.id, e.employeeId, e.emailPersonal,
                                                      e.contactNumber, e.fullName, e.firstName, e.lastName, e.fatherName,
                                                      e.motherName, d.id, d.name))
            .from(ed)
            .leftJoin(ed.employee, e)
            .leftJoin(ed.department, d)
            .where(predicate)
            .orderBy(ed.createdBy.desc())
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset())
            .fetch();
        
        return new PageImpl<>(employeeDepartmentProjectionList, pageable, query.fetchCount());
    }
    
    public Page<EmployeeDepartmentProjection> getAllEmployeeDepartmentList(EmployeeDepartmentSearchDto employeeDepartmentSearchDto) {
        
        final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
        final QDepartment d = QDepartment.department;
        final QEmployee e = QEmployee.employee;
        
        Predicate predicate = employeeDepartmentSearch(employeeDepartmentSearchDto);
        
        final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);
        List<EmployeeDepartmentProjection> employeeDepartmentProjectionList = query
            .select(new QEmployeeDepartmentProjection(ed.id, e.id, e.employeeId, e.emailPersonal,
                                                      e.contactNumber, e.fullName, e.firstName, e.lastName, e.fatherName,
                                                      e.motherName, d.id, d.name))
            .from(ed)
            .leftJoin(ed.employee, e)
            .leftJoin(ed.department, d)
            .where(predicate)
            .orderBy(ed.createdBy.desc())
            .fetch();
        return new PageImpl<>(employeeDepartmentProjectionList);
    }
    
    public List<EmployeeDepartmentProjection> getByLoggedInEmployeeId() {
        String employeeId = currentEmployeeProvider.getCurrentEmployee().getUserId();
        final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
        final QDepartment d = QDepartment.department;
        final QEmployee e = QEmployee.employee;
        
        final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);
        return query.from(ed)
            .leftJoin(ed.employee, e)
            .leftJoin(ed.department, d)
            .where(
                ed.enabled.eq(true)
                    .and(ed.employeeId.eq(employeeId))
            )
            .orderBy(ed.createdBy.desc())
            .select(new QEmployeeDepartmentProjection(ed.id, e.id, e.employeeId, e.emailPersonal,
                                                      e.contactNumber, e.fullName, e.firstName, e.lastName, e.fatherName,
                                                      e.motherName, d.id, d.name))
            .fetch();
    }
}
