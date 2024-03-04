package co.egen.somch.registration.service;

import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.registration.dto.projection.EmployeeStoreProjection;
import co.egen.somch.registration.dto.projection.QEmployeeStoreProjection;
import co.egen.somch.registration.entity.DepartmentRoom;
import co.egen.somch.registration.entity.QEmployee;
import co.egen.somch.registration.entity.QEmployeeResourceWiseAccess;
import co.egen.somch.registration.repository.EmployeeResourceWiseAccessRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeResourceWiseAccessServiceForStore {

  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final EntityManager entityManager;

  public List<EmployeeStoreProjection> storeListByCurrentEmployee(List<ResourceWiseAccessEnum> resourceWiseAccessEnumList) {
    String currentEmployeeId = currentEmployeeProvider.getCurrentEmployee().getId();
    final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
    final QEmployee qEmployee = QEmployee.employee;
    final JPAQuery<QEmployeeStoreProjection> query = new JPAQuery<>(entityManager);
    query.from(qEmployeeResourceWiseAccess)
      .leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
      .where(qEmployeeResourceWiseAccess.employeeId.eq(currentEmployeeId)
        .and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(ResourceEnum.STORE))
        .and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(resourceWiseAccessEnumList))
      );
    return query
      .select(new QEmployeeStoreProjection(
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
        qEmployeeResourceWiseAccess.resourceId,
        qEmployeeResourceWiseAccess.resourceName,
        qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
        qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue,
        qEmployeeResourceWiseAccess.isDefault))
      .fetch();
  }

  public Page<EmployeeStoreProjection> getEmployeeWiseStore(EmployeeResourceWiseAccessSearchDto employeeResourceWiseAccessSearchDto) {
    final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
    final QEmployee qEmployee = QEmployee.employee;
    final JPAQuery<DepartmentRoom> query = new JPAQuery<>(entityManager);
    BooleanBuilder whereCondition = new BooleanBuilder();
    if (!CollectionUtils.isEmpty(employeeResourceWiseAccessSearchDto.getEmployeeIdList())) {
      whereCondition.and(qEmployeeResourceWiseAccess.employeeId.in(employeeResourceWiseAccessSearchDto.getEmployeeIdList()));
    }
    if (Objects.nonNull(employeeResourceWiseAccessSearchDto.getEmployeeId())) {
      whereCondition.and(qEmployeeResourceWiseAccess.employeeId.eq(employeeResourceWiseAccessSearchDto.getEmployeeId()));
    }
    if (!StringUtils.isEmpty(employeeResourceWiseAccessSearchDto.getResourceId())) {
      whereCondition.and(qEmployeeResourceWiseAccess.resourceId.eq(employeeResourceWiseAccessSearchDto.getResourceId()));
    }
    if (!CollectionUtils.isEmpty(employeeResourceWiseAccessSearchDto.getResourceIdList())) {
      whereCondition.and(qEmployeeResourceWiseAccess.resourceId.in(employeeResourceWiseAccessSearchDto.getResourceIdList()));
    }
    if (ObjectUtils.isNotEmpty(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKey())) {
      whereCondition.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.eq(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKey()));
    }
    if (!CollectionUtils.isEmpty(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKeyList())) {
      whereCondition.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(employeeResourceWiseAccessSearchDto.getResourceWiseAccessEnumKeyList()));
    }
    whereCondition.and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(ResourceEnum.STORE));
    whereCondition.and(qEmployeeResourceWiseAccess.enabled.eq(Boolean.TRUE));
    query.from(qEmployeeResourceWiseAccess)
      .leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
      .where(whereCondition);
    List<EmployeeStoreProjection> employeeRoomProjectionList = query
      .select(new QEmployeeStoreProjection(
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
        qEmployeeResourceWiseAccess.resourceId,
        qEmployeeResourceWiseAccess.resourceName,
        qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.stringValue(),
        qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue,
        qEmployeeResourceWiseAccess.isDefault
      ))
      .fetch();
    return new PageImpl<>(employeeRoomProjectionList);
  }

}
