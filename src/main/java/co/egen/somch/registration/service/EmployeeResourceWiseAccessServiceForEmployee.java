package co.egen.somch.registration.service;

import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.registration.controller.request_dto.EmployeeListByResourceListSearchDto;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.registration.dto.projection.EmployeeWiseEmployeeProjection;
import co.egen.somch.registration.dto.projection.QEmployeeWiseEmployeeProjection;
import co.egen.somch.registration.entity.DepartmentRoom;
import co.egen.somch.registration.entity.QEmployee;
import co.egen.somch.registration.entity.QEmployeeResourceWiseAccess;
import co.egen.somch.registration.service.predicate.EmployeeResourceWiseAccessPredicateService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeResourceWiseAccessServiceForEmployee {

  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final EntityManager entityManager;

  public List<EmployeeWiseEmployeeProjection> employeeListByCurrentEmployee(EmployeeListByResourceListSearchDto employeeListByResourceListSearchDto) {

    Predicate predicate = EmployeeResourceWiseAccessPredicateService.searchEmployeeList(employeeListByResourceListSearchDto);

    String currentEmployeeId = currentEmployeeProvider.getCurrentEmployee().getId();
    QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
    QEmployeeResourceWiseAccess qEmployeeResourceWiseAccessSub = new QEmployeeResourceWiseAccess("resourceAccessSub");
    QEmployee qEmployee = QEmployee.employee;
    //QEmployee empResource2 = new QEmployee("empResource2");


    final JPAQuery<QEmployeeResourceWiseAccess> query = new JPAQuery<>(entityManager);
    query.from(qEmployeeResourceWiseAccess)
      .leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
      .where(predicate, qEmployeeResourceWiseAccess.id.in(
        JPAExpressions.select(qEmployeeResourceWiseAccessSub.resourceId)
          .from(qEmployeeResourceWiseAccessSub)
          .where(qEmployeeResourceWiseAccessSub.employeeId.eq(currentEmployeeId)
            .and(qEmployeeResourceWiseAccessSub.resourceEnumKey.eq(ResourceEnum.EMPLOYEE)
              .and(qEmployeeResourceWiseAccessSub.resourceWiseAccessEnumKey.in(employeeListByResourceListSearchDto.getResourceWiseAccessEnumList()))
              .and(qEmployeeResourceWiseAccessSub.enabled.eq(true))))));
    List<EmployeeWiseEmployeeProjection> employeeRoomProjectionList = query
      .select(new QEmployeeWiseEmployeeProjection(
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
        qEmployee.employeeTypeEnumKey,
        qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
        qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue
      ))
      .fetch();
    return employeeRoomProjectionList;

  }


  public Page<EmployeeWiseEmployeeProjection> employeeListByEmployeeList(EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {
    final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
    final QEmployee qEmployee = QEmployee.employee;
    final QEmployee qEmployee2 = QEmployee.employee;

    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
    query.from(qEmployeeResourceWiseAccess)
      .leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
      .leftJoin(qEmployee2).on(qEmployeeResourceWiseAccess.resourceId.eq(qEmployee2.id))
      .where(qEmployeeResourceWiseAccess.resourceId.in(employeeResourceWiseAccessSearchDto.getResourceIdList())
        .and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(ResourceEnum.EMPLOYEE))
        .and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKeyList()))
      );
    List<EmployeeWiseEmployeeProjection> employeeRoomProjectionList = query
      .select(new QEmployeeWiseEmployeeProjection(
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
        qEmployee.employeeTypeEnumKey,
        qEmployee2.id,
        qEmployee2.employeeNcId,
        qEmployee2.emailPersonal,
        qEmployee2.contactNumber,
        qEmployee2.fullName,
        qEmployee2.firstName,
        qEmployee2.lastName,
        qEmployee2.fatherName,
        qEmployee2.motherName,
        qEmployee2.employeeTypeEnumKey,
        qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
        qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue
      ))
      .fetch();

    return new PageImpl<>(employeeRoomProjectionList);
  }
}
