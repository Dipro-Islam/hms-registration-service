package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.controller.request_dto.EmployeeDepartmentSearchDto;
import co.egen.somch.registration.dto.EmployeeDepartmentDto;
import co.egen.somch.registration.dto.projection.EmployeeDepartmentProjection;
import co.egen.somch.registration.dto.projection.QEmployeeDepartmentProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.proxy.authorization_service.AuthorizationServiceProxyImpl;
import co.egen.somch.registration.repository.DepartmentRepository;
import co.egen.somch.registration.repository.EmployeeDepartmentRepository;
import co.egen.somch.registration.repository.EmployeeRepository;
import co.egen.somch.registration.repository.PatientAccountRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.transform.EmployeeDepartmentTransformService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.QueryResults;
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
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class EmployeeDepartmentService {

    private final EntityManager entityManager;
    private final EmployeeDepartmentRepository employeeDepartmentRepository;
    private final EntityValidationService entityValidationService;

    private final PatientAccountRepository patientAccountRepository;
    private final DepartmentRepository departmentRepository;
    private final AuthorizationServiceProxyImpl authorizationServiceProxyImpl;
    private final EmployeeRepository employeeRepository;


    public EmployeeDepartmentDto save(EmployeeDepartmentDto employeeDepartmentDto) {
        // Validation check
        Employee employee = entityValidationService.validateEmployee(employeeDepartmentDto.getEmployeePkId());
        Department department = entityValidationService.validateDepartment(employeeDepartmentDto.getDepartmentId());

        EmployeeDepartment employeeDepartment = new EmployeeDepartment();
        employeeDepartment.setDepartment(department);
        employeeDepartment.setEmployee(employee);
        employeeDepartmentRepository.save(employeeDepartment);
        return EmployeeDepartmentTransformService.mapEmployeeDepartmentDto(employeeDepartment, new EmployeeDepartmentDto());
    }


    public EmployeeDepartmentDto update(String id, EmployeeDepartmentDto employeeDepartmentDto) {
        Optional<EmployeeDepartment> employeeDepartmentOptional = employeeDepartmentRepository.findById(id);
        if (employeeDepartmentOptional.isEmpty()) {
            throw new NotFoundException(String.format("EmployeeDepartment not found with id [%s]", id));
        }
        var ref = new Object() {
            EmployeeDepartment updatedEmployeeDepartment;
        };
        Employee employee = entityValidationService.validateEmployee(employeeDepartmentDto.getEmployeePkId());
        Department department = entityValidationService.validateDepartment(employeeDepartmentDto.getDepartmentId());
        employeeDepartmentOptional.ifPresent(employeeDepartment -> {
            employeeDepartment.setEmployee(employee);
            employeeDepartment.setDepartment(department);
            ref.updatedEmployeeDepartment = employeeDepartmentRepository.save(employeeDepartment);
        });
        return EmployeeDepartmentTransformService.mapEmployeeDepartmentDto(ref.updatedEmployeeDepartment, new EmployeeDepartmentDto());
    }

    public void disableEmployeeDepartment(String id) {
        Optional<EmployeeDepartment> employeeDepartmentOptional = employeeDepartmentRepository.findById(id);
        if (employeeDepartmentOptional.isEmpty()) {
            throw new NotFoundException(String.format("EmployeeDepartment not found with id [%s]", id));
        }
        employeeDepartmentOptional.ifPresent(employeeDepartment -> {
            employeeDepartment.setEnabled(false);
            employeeDepartmentRepository.save(employeeDepartment);
        });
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

        BooleanBuilder whereCondition = new BooleanBuilder();
        if (!StringUtils.isEmpty(employeeDepartmentSearchDto.getSearchTerm())) {
            whereCondition.or(ed.employeeId.eq(employeeDepartmentSearchDto.getSearchTerm()));
            whereCondition.or(ed.employee.fullName.containsIgnoreCase(employeeDepartmentSearchDto.getSearchTerm()));
            whereCondition.or(ed.employee.firstName.containsIgnoreCase(employeeDepartmentSearchDto.getSearchTerm()));
            whereCondition.or(ed.employee.lastName.containsIgnoreCase(employeeDepartmentSearchDto.getSearchTerm()));
            whereCondition.or(ed.employee.employeeId.containsIgnoreCase(employeeDepartmentSearchDto.getSearchTerm()));
            whereCondition.or(ed.departmentId.eq(employeeDepartmentSearchDto.getSearchTerm()));
            whereCondition.or(ed.department.name.containsIgnoreCase(employeeDepartmentSearchDto.getSearchTerm()));
        }
        Pageable pageable = PageRequest.of(employeeDepartmentSearchDto.getPage(), employeeDepartmentSearchDto.getSize());
        final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);

        List<EmployeeDepartmentProjection> employeeDepartmentProjectionList = query
                .select(new QEmployeeDepartmentProjection(ed.id, e.id, e.employeeId, e.emailPersonal,
                        e.contactNumber, e.fullName, e.firstName, e.lastName, e.fatherName,
                        e.motherName, d.id, d.name))
                .from(ed)
                .leftJoin(ed.employee, e)
                .leftJoin(ed.department, d)
                .where(whereCondition.and(ed.enabled.eq(true)))
                .orderBy(ed.createdBy.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset())
                .fetch();
        return new PageImpl<>(employeeDepartmentProjectionList, pageable, query.fetchCount());

    }

    public Page<EmployeeDepartmentProjection> getAllEmployeeDepartmentList() {
        final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
        final QDepartment d = QDepartment.department;
        final QEmployee e = QEmployee.employee;

        final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);
        List<EmployeeDepartmentProjection> employeeDepartmentProjectionList = query
                .select(new QEmployeeDepartmentProjection(ed.id, e.id, e.employeeId, e.emailPersonal,
                        e.contactNumber, e.fullName, e.firstName, e.lastName, e.fatherName,
                        e.motherName, d.id, d.name))
                .from(ed)
                .leftJoin(ed.employee, e)
                .leftJoin(ed.department, d)
                .where(ed.enabled.eq(true))
                .orderBy(ed.createdBy.desc())
                .fetch();
        return new PageImpl<>(employeeDepartmentProjectionList);
    }

    public List<EmployeeDepartmentProjection> getByEmployeeId(String employeeId) {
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
