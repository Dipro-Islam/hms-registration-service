package co.egen.somch.registration.service;

import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.registration.dto.projection.EmployeeBranchProjection;
import co.egen.somch.registration.dto.projection.QEmployeeBranchProjection;
import co.egen.somch.registration.entity.DepartmentRoom;
import co.egen.somch.registration.entity.QBranch;
import co.egen.somch.registration.entity.QEmployee;
import co.egen.somch.registration.entity.QEmployeeResourceWiseAccess;
import co.egen.somch.registration.repository.EmployeeResourceWiseAccessRepository;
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
public class EmployeeResourceWiseAccessServiceForBranch {

  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final EntityManager entityManager;
  private final EmployeeResourceWiseAccessRepository employeeResourceWiseAccessRepository;

  public Page<EmployeeBranchProjection> branchListByCurrentEmployee() {
    String currentEmployeeId = currentEmployeeProvider.getCurrentEmployee().getId();
    final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
    final QEmployee qEmployee = QEmployee.employee;
    final QBranch qBranch = QBranch.branch;

    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
    query.from(qEmployeeResourceWiseAccess)
      .leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
      .leftJoin(qBranch).on(qEmployeeResourceWiseAccess.resourceId.eq(qBranch.id))
      .where(qEmployeeResourceWiseAccess.employeeId.eq(currentEmployeeId)
        .and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(ResourceEnum.BRANCH))
      );
    List<EmployeeBranchProjection> employeeBranchProjectionList = query
      .select(new QEmployeeBranchProjection(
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
        qBranch.id,
        qBranch.name,
        qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
        qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue))
      .fetch();
    return new PageImpl<>(employeeBranchProjectionList);
  }

  public Page<EmployeeBranchProjection> employeeListByBranchList(List<String> branchList) {
    return new PageImpl<>(null);
  }

}
