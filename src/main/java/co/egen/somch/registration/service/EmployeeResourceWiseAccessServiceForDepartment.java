package co.egen.somch.registration.service;

import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.registration.controller.request_dto.EmployeeListByResourceListSearchDto;
import co.egen.somch.registration.dto.projection.EmployeeDepartmentProjection;
import co.egen.somch.registration.dto.projection.QEmployeeDepartmentProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.EmployeeResourceWiseAccessRepository;
import co.egen.somch.registration.service.predicate.EmployeeResourceWiseAccessPredicateService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeResourceWiseAccessServiceForDepartment {

  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final EntityManager entityManager;


  public List<EmployeeDepartmentProjection> departmentListByCurrentEmployee(List<ResourceWiseAccessEnum> resourceWiseAccessEnumList) {
    //Predicate predicate = departmentSearch(departmentSearchDto);
    String currentEmployeeId = currentEmployeeProvider.getCurrentEmployee().getId();
    QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
    final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccessSub = new QEmployeeResourceWiseAccess("resourceAccessSub");
    final QEmployee qEmployee = QEmployee.employee;
    final QDepartment qDepartment = QDepartment.department;

    final JPAQuery<EmployeeResourceWiseAccess> query = new JPAQuery<>(entityManager);
    query.from(qEmployeeResourceWiseAccess)
      .leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
      .leftJoin(qDepartment).on(qEmployeeResourceWiseAccess.resourceId.eq(qDepartment.id))
      .where(qEmployeeResourceWiseAccess.employeeId.eq(currentEmployeeId)
        .and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(ResourceEnum.DEPARTMENT))
        .and(qEmployeeResourceWiseAccess.enabled.eq(true))
        .and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(resourceWiseAccessEnumList))
      );
    List<EmployeeDepartmentProjection> employeeDepartmentProjectionList = new ArrayList<>(query.select(
        new QEmployeeDepartmentProjection(
          qEmployeeResourceWiseAccess.id,
          qEmployee.id,
          qEmployee.employeeNcId,
          qEmployee.emailPersonal,
          qEmployee.contactNumber,
          qEmployee.fullName,
          qEmployee.firstName,
          qEmployee.lastName,
          qEmployee.fatherName,
          qEmployee.motherName,
          qDepartment.id,
          qDepartment.name,
          qDepartment.opd,
          qDepartment.ipd,
          qDepartment.dental,
          qDepartment.eye,
          qDepartment.emergency,
          qDepartment.therapy,
          qDepartment.radiology,
          qDepartment.pathology,
          qDepartment.laboratory,
          qDepartment.bloodBank,
          qDepartment.ot,
          qDepartment.icu,
          qDepartment.gynecology,
          qDepartment.telemedicine,
          qDepartment.other,
          qDepartment.defaultFlag,
          qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
          qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue,
          qEmployeeResourceWiseAccess.isDefault))
      .fetch());


    final JPAQuery<EmployeeResourceWiseAccess> queryAuthTrans = new JPAQuery<>(entityManager);
    queryAuthTrans.from(qEmployeeResourceWiseAccess)
      .leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
      .leftJoin(qDepartment).on(qEmployeeResourceWiseAccess.resourceId.eq(qDepartment.id))
      .where(qEmployeeResourceWiseAccess.id.in(JPAExpressions.select(qEmployeeResourceWiseAccessSub.resourceId)
          .from(qEmployeeResourceWiseAccessSub)
          .where(qEmployeeResourceWiseAccessSub.employeeId.eq(currentEmployeeId)
            .and(qEmployeeResourceWiseAccessSub.resourceEnumKey.eq(ResourceEnum.EMPLOYEE))
            .and(qEmployeeResourceWiseAccessSub.resourceWiseAccessEnumKey.in(resourceWiseAccessEnumList))
            .and(qEmployeeResourceWiseAccess.enabled.eq(true))))
        .and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(ResourceEnum.DEPARTMENT))
        .and(qEmployeeResourceWiseAccess.enabled.eq(true))
        .and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(resourceWiseAccessEnumList))
      );
    employeeDepartmentProjectionList.addAll(queryAuthTrans.select(new QEmployeeDepartmentProjection(
        qEmployeeResourceWiseAccess.id,
        qEmployee.id,
        qEmployee.employeeNcId,
        qEmployee.emailPersonal,
        qEmployee.contactNumber,
        qEmployee.fullName,
        qEmployee.firstName,
        qEmployee.lastName,
        qEmployee.fatherName,
        qEmployee.motherName,
        qDepartment.id,
        qDepartment.name,
        qDepartment.opd,
        qDepartment.ipd,
        qDepartment.dental,
        qDepartment.eye,
        qDepartment.emergency,
        qDepartment.therapy,
        qDepartment.radiology,
        qDepartment.pathology,
        qDepartment.laboratory,
        qDepartment.bloodBank,
        qDepartment.ot,
        qDepartment.icu,
        qDepartment.gynecology,
        qDepartment.telemedicine,
        qDepartment.other,
        qDepartment.defaultFlag,
        qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
        qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue,
        qEmployeeResourceWiseAccess.isDefault
      ))
      .fetch());

    if (CollectionUtils.isEmpty(employeeDepartmentProjectionList)) {
      return List.of();
    }
    return employeeDepartmentProjectionList.stream()
      .sorted(Comparator.comparing(EmployeeDepartmentProjection::getDepartmentName, Comparator.nullsFirst(Comparator.naturalOrder())))
      .collect(Collectors.toList());

  }

  public Page<EmployeeDepartmentProjection> employeeListByDepartmentList(
    EmployeeListByResourceListSearchDto employeeListByResourceListSearchDto) {
    Predicate predicate = EmployeeResourceWiseAccessPredicateService.searchEmployeeList(employeeListByResourceListSearchDto);
    final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
    final QEmployee qEmployee = QEmployee.employee;
    final QDepartment qDepartment = QDepartment.department;

    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
    query.from(qEmployeeResourceWiseAccess)
      .leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id)).fetchJoin()
      .leftJoin(qDepartment).on(qEmployeeResourceWiseAccess.resourceId.eq(qDepartment.id))
      .where(predicate);
    List<EmployeeDepartmentProjection> employeeDepartmentProjectionList = query
      .select(new QEmployeeDepartmentProjection(
        qEmployeeResourceWiseAccess.id,
        qEmployee.id,
        qEmployee.employeeNcId,
        qEmployee.emailPersonal,
        qEmployee.contactNumber,
        qEmployee.fullName,
        qEmployee.firstName,
        qEmployee.lastName,
        qEmployee.fatherName,
        qEmployee.motherName,
        qDepartment.id,
        qDepartment.name,
        qDepartment.opd,
        qDepartment.ipd,
        qDepartment.dental,
        qDepartment.eye,
        qDepartment.emergency,
        qDepartment.therapy,
        qDepartment.radiology,
        qDepartment.pathology,
        qDepartment.laboratory,
        qDepartment.bloodBank,
        qDepartment.ot,
        qDepartment.icu,
        qDepartment.gynecology,
        qDepartment.telemedicine,
        qDepartment.other,
        qDepartment.defaultFlag,
        qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
        qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue,
        qEmployeeResourceWiseAccess.isDefault))
      .fetch();

    return new PageImpl<>(employeeDepartmentProjectionList);
  }


}
