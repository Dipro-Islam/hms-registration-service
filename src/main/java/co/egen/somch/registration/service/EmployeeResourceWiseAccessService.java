package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessDto;
import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.registration.dto.projection.EmployeeResourceWiseAccessProjection;
import co.egen.somch.registration.dto.projection.QEmployeeResourceWiseAccessProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.registration.repository.*;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.EmployeeResourceWiseAccessPredicateService;
import co.egen.somch.registration.service.transform.EmployeeResourceWiseAccessTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.hibernate.DuplicateMappingException;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeResourceWiseAccessService {

  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final EntityManager entityManager;
  private final EmployeeResourceWiseAccessRepository employeeResourceWiseAccessRepository;
  private final EntityValidationService entityValidationService;
  private final EmployeeRepository employeeRepository;
  private final BranchRepository branchRepository;
  private final DepartmentRepository departmentRepository;
  private final RoomRepository roomRepository;

  public Boolean save(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    if (entityValidationService.validateDuplicateResourceWiseAccess(employeeResourceWiseAccessDto)) {
      return false;
    } else {
      EmployeeResourceWiseAccess employeeResourceWiseAccess = EmployeeResourceWiseAccessTransformService
          .mapEmployeeResourceWiseAccess(employeeResourceWiseAccessDto);
      employeeResourceWiseAccess.setEnabled(employeeResourceWiseAccessDto.getEnabled());
      employeeResourceWiseAccessRepository.save(employeeResourceWiseAccess);
      return true;
    }
  }

  public Page<EmployeeResourceWiseAccessDto> searchEmployeeResourceWiseAccessPage(EmployeeResourceWiseAccessSearchDto employeeResourceAccessSearchDto) {
    Predicate predicate = EmployeeResourceWiseAccessPredicateService.employeeResourceAccessSearch(employeeResourceAccessSearchDto);
    Pageable pageable = PageRequest.of(employeeResourceAccessSearchDto.getPage(), employeeResourceAccessSearchDto.getSize(),
        Sort.by("createdDate").descending());
    Page<EmployeeResourceWiseAccess> employeeResourceAccessPage = employeeResourceWiseAccessRepository.findAll(predicate, pageable);
    List<EmployeeResourceWiseAccessDto> employeeResourceAccessList = employeeResourceAccessPage.getContent().stream()
        .map(EmployeeResourceWiseAccessTransformService::mapEmployeeResourceWiseAccessDto)
        .map(itm -> getResourceName(itm)).collect(Collectors.toList());
    return new PageImpl<>(employeeResourceAccessList, pageable, employeeResourceAccessPage.getTotalElements());
  }

  public Page<EmployeeResourceWiseAccessDto> searchEmployeeResourceWiseAccessList(EmployeeResourceWiseAccessSearchDto employeeResourceAccessSearchDto) {
    Predicate predicate = EmployeeResourceWiseAccessPredicateService.employeeResourceAccessSearch(employeeResourceAccessSearchDto);
    Iterable<EmployeeResourceWiseAccess> employeeResourceAccessIterable = employeeResourceWiseAccessRepository.findAll(predicate);
    List<EmployeeResourceWiseAccessDto> employeeResourceWiseAccessDtoList = StreamSupport
        .stream(employeeResourceAccessIterable.spliterator(), true)
        .collect(Collectors.toList()).stream()
        .map(EmployeeResourceWiseAccessTransformService::mapEmployeeResourceWiseAccessDto)
        .map(itm -> getResourceName(itm)).collect(Collectors.toList());
    return new PageImpl<>(employeeResourceWiseAccessDtoList);
  }


  public Page<EmployeeResourceWiseAccessProjection> resourceWiseAccessPage(EmployeeResourceWiseAccessSearchDto searchDto) {
    Predicate predicate = EmployeeResourceWiseAccessPredicateService.resourceWiseAccessSearch(searchDto);
    Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(),
        Sort.by("createdDate").descending());

    final JPAQuery<EmployeeResourceWiseAccess> query = new JPAQuery<>(entityManager);
    final QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
    final QEmployee qEmployee = QEmployee.employee;
    List<EmployeeResourceWiseAccessProjection> projectionList = new ArrayList<>();

    if (searchDto.getResourceEnumKey().equals(ResourceEnum.BRANCH)) {
      final QBranch qBranch = QBranch.branch;
      query.from(qEmployeeResourceWiseAccess)
          .leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
          .leftJoin(qBranch).on(qEmployeeResourceWiseAccess.resourceId.eq(qBranch.id))
          .where(predicate)
          .orderBy()
          .limit(pageable.getPageSize())
          .offset(pageable.getOffset());
      projectionList = query.select(new QEmployeeResourceWiseAccessProjection(qEmployeeResourceWiseAccess.id,
              qEmployee.id, qEmployee.fullName, qEmployeeResourceWiseAccess.resourceEnumValue,
              qBranch.id, qBranch.name,
              qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey,
              qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue,
              qEmployeeResourceWiseAccess.isDefault, qEmployeeResourceWiseAccess.enabled))
          .fetch();
    } else if (searchDto.getResourceEnumKey().equals(ResourceEnum.DEPARTMENT)) {
      final QDepartment qDepartment = QDepartment.department;
      query.from(qEmployeeResourceWiseAccess)
          .leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
          .leftJoin(qDepartment).on(qEmployeeResourceWiseAccess.resourceId.eq(qDepartment.id))
          .where(predicate)
          .orderBy()
          .limit(pageable.getPageSize())
          .offset(pageable.getOffset());
      projectionList = query.select(new QEmployeeResourceWiseAccessProjection(
              qEmployeeResourceWiseAccess.id,
              qEmployee.id, qEmployee.fullName,
              qEmployeeResourceWiseAccess.resourceEnumValue,
              qDepartment.id, qDepartment.name,
              qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey,
              qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue,
              qEmployeeResourceWiseAccess.isDefault,
              qEmployeeResourceWiseAccess.enabled))
          .fetch();
    } else if (searchDto.getResourceEnumKey().equals(ResourceEnum.ROOM)) {
      final QRoom qRoom = QRoom.room;
      query.from(qEmployeeResourceWiseAccess)
          .leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
          .leftJoin(qRoom).on(qEmployeeResourceWiseAccess.resourceId.eq(qRoom.id))
          .where(predicate)
          .orderBy()
          .limit(pageable.getPageSize())
          .offset(pageable.getOffset());
      projectionList = query.select(new QEmployeeResourceWiseAccessProjection(
              qEmployeeResourceWiseAccess.id,
              qEmployee.id, qEmployee.fullName,
              qEmployeeResourceWiseAccess.resourceEnumValue,
              qRoom.id, qRoom.name,
              qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey,
              qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue,
              qEmployeeResourceWiseAccess.isDefault,
              qEmployeeResourceWiseAccess.enabled))
          .fetch();
    } else if (searchDto.getResourceEnumKey().equals(ResourceEnum.STORE)) {
      List<EmployeeResourceWiseAccess> employeeResourceWiseAccessList = query.from(qEmployeeResourceWiseAccess)
          .leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
          .where(predicate)
          .orderBy()
          .limit(pageable.getPageSize())
          .offset(pageable.getOffset())
          .fetch();
      projectionList = employeeResourceWiseAccessList.stream()
          .map(itm -> {
            var employeeResourceWiseAccessProjection = new EmployeeResourceWiseAccessProjection();
            BeanUtils.copyProperties(itm, employeeResourceWiseAccessProjection);
            employeeRepository.findById(itm.getEmployeeId()).ifPresent(employee -> {
              employeeResourceWiseAccessProjection.setEmployeeName(employee.getFullName());
            });
            return employeeResourceWiseAccessProjection;
          }).collect(Collectors.toList());
    } else if (searchDto.getResourceEnumKey().equals(ResourceEnum.DISCOUNT)) {
      List<EmployeeResourceWiseAccess> employeeResourceWiseAccessList = query.from(qEmployeeResourceWiseAccess)
          .leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
          .where(predicate)
          .orderBy()
          .limit(pageable.getPageSize())
          .offset(pageable.getOffset())
          .fetch();
      projectionList = employeeResourceWiseAccessList.stream()
          .map(itm -> {
            var employeeResourceWiseAccessProjection = new EmployeeResourceWiseAccessProjection();
            BeanUtils.copyProperties(itm, employeeResourceWiseAccessProjection);
            employeeRepository.findById(itm.getEmployeeId()).ifPresent(employee -> {
              employeeResourceWiseAccessProjection.setEmployeeName(employee.getFullName());
            });
            return employeeResourceWiseAccessProjection;
          }).collect(Collectors.toList());
    } else if (searchDto.getResourceEnumKey().equals(ResourceEnum.EMPLOYEE)) {

      List<EmployeeResourceWiseAccess> employeeResourceWiseAccessList = query.from(qEmployeeResourceWiseAccess)
          .leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id)).fetchJoin()
          .where(predicate)
          .orderBy()
          .limit(pageable.getPageSize())
          .offset(pageable.getOffset())
          .fetch();

      projectionList = employeeResourceWiseAccessList.stream()
          .map(itm -> {
            var employeeResourceWiseAccessProjection = new EmployeeResourceWiseAccessProjection();
            BeanUtils.copyProperties(itm, employeeResourceWiseAccessProjection);
            employeeRepository.findById(itm.getEmployeeId()).ifPresent(employee -> {
              employeeResourceWiseAccessProjection.setEmployeeName(employee.getFullName());
            });
            employeeResourceWiseAccessRepository.findById(itm.getResourceId()).ifPresent(rwa -> {
              employeeRepository.findById(rwa.getEmployeeId()).ifPresent(employee -> {
                employeeResourceWiseAccessProjection.setResourceName(employee.getFullName());
              });
            });
            return employeeResourceWiseAccessProjection;
          }).collect(Collectors.toList());
    }

    return new PageImpl<>(projectionList, pageable, query.fetchCount());

  }


  public EmployeeResourceWiseAccessDto storeAccessSave (EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto){

    if (entityValidationService.validateDuplicateResourceWiseAccess(employeeResourceWiseAccessDto)) {
      throw new IllegalArgumentException("Store access already given !!!!");
    }

    EmployeeResourceWiseAccess employeeResourceWiseAccess = EmployeeResourceWiseAccessTransformService
        .mapEmployeeResourceWiseAccess(employeeResourceWiseAccessDto);
    employeeResourceWiseAccess.setEnabled(employeeResourceWiseAccessDto.getEnabled());
    employeeResourceWiseAccessRepository.save(employeeResourceWiseAccess);

    BeanUtils.copyProperties(employeeResourceWiseAccess, employeeResourceWiseAccessDto);
    return employeeResourceWiseAccessDto;
  }

  public EmployeeResourceWiseAccessDto storeAccessUpdate (EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto)
  {

    EmployeeResourceWiseAccess employeeResourceWiseAccess = entityValidationService
        .validateEmployeeResourceWiseAccess(employeeResourceWiseAccessDto.getId());

    BeanUtils.copyProperties(employeeResourceWiseAccessDto, employeeResourceWiseAccess);

    employeeResourceWiseAccess.setEnabled(employeeResourceWiseAccessDto.getEnabled());
    employeeResourceWiseAccessRepository.save(employeeResourceWiseAccess);

    BeanUtils.copyProperties(employeeResourceWiseAccess, employeeResourceWiseAccessDto);
    return employeeResourceWiseAccessDto;
  }

  public EmployeeResourceWiseAccessDto authorityTransferSave (EmployeeResourceWiseAccessDto
                                                                  employeeResourceWiseAccessDto){

    if (entityValidationService.validateDuplicateResourceWiseAccess(employeeResourceWiseAccessDto)) {
      throw new IllegalArgumentException(String
          .format("Duplicate resource id found [%s] with ResourceWiseAccessEnum [%s]",
              employeeResourceWiseAccessDto.getResourceId(),
              employeeResourceWiseAccessDto.getResourceWiseAccessEnumKey()));
    }

    EmployeeResourceWiseAccess employeeResourceWiseAccess = EmployeeResourceWiseAccessTransformService
        .mapEmployeeResourceWiseAccess(employeeResourceWiseAccessDto);
    employeeResourceWiseAccessRepository.findById(employeeResourceWiseAccessDto.getResourceId())
        .ifPresent(itm -> {
          employeeResourceWiseAccess.setResourceEnumKey(ResourceEnum.EMPLOYEE);
          employeeResourceWiseAccess.setResourceEnumValue(ResourceEnum.EMPLOYEE.getValue());
          employeeResourceWiseAccess.setResourceWiseAccessEnumKey(itm.getResourceWiseAccessEnumKey());
          employeeResourceWiseAccess.setResourceWiseAccessEnumValue(itm.getResourceWiseAccessEnumValue());
        });
    employeeResourceWiseAccess.setEnabled(employeeResourceWiseAccessDto.getEnabled());
    employeeResourceWiseAccessRepository.save(employeeResourceWiseAccess);

    return employeeResourceWiseAccessDto;
  }



  public EmployeeResourceWiseAccessDto authorityTransferUpdate (EmployeeResourceWiseAccessDto
                                                                    employeeResourceWiseAccessDto){

    Objects.requireNonNull(employeeResourceWiseAccessDto.getId());
    EmployeeResourceWiseAccess employeeResourceWiseAccess = entityValidationService
        .validateEmployeeResourceWiseAccess(employeeResourceWiseAccessDto.getId());
    BeanUtils.copyProperties(employeeResourceWiseAccessDto, employeeResourceWiseAccess);

    employeeResourceWiseAccessRepository.save(employeeResourceWiseAccess);

    BeanUtils.copyProperties(employeeResourceWiseAccess, employeeResourceWiseAccessDto);

    return employeeResourceWiseAccessDto;
  }

  public Boolean isValidAccessForRequisitionAuthorityOnBehalfOf (EmployeeResourceWiseAccessDto
                                                                     employeeResourceWiseAccessDto){

    List<EmployeeResourceWiseAccess> employeeResourceWiseAccessList = employeeResourceWiseAccessRepository
        .findAllByEmployeeIdAndResourceEnumKeyAndResourceWiseAccessEnumKeyAndEnabledTrue(
            employeeResourceWiseAccessDto.getEmployeeId(), ResourceEnum.STORE, ResourceWiseAccessEnum.REQUISITION_AUTHORITY_STORE_WISE
        );

    if (employeeResourceWiseAccessList.size() == 0) {
      throw new IllegalArgumentException(String
          .format("Employee doesn't have any access right to Store wise Requisition"));
    }

    List<EmployeeResourceWiseAccess> employeeTransferToResourceWiseAccessList = employeeResourceWiseAccessRepository
        .findAllByEmployeeIdAndResourceEnumKeyAndEnabledTrue(
            employeeResourceWiseAccessDto.getResourceId(), ResourceEnum.STORE
        );

    if (employeeTransferToResourceWiseAccessList.size() == 0) {
      throw new IllegalArgumentException(String
          .format("Transfer To Employee ID doesn't have any access to Store"));
    }
    return Boolean.TRUE;
  }

  public EmployeeResourceWiseAccessDto getResourceWiseAccessInfo (String id){

    var employeeResourceWiseAccessDto = new EmployeeResourceWiseAccessDto();

    EmployeeResourceWiseAccess employeeResourceWiseAccess = entityValidationService
        .validateEmployeeResourceWiseAccess(id);
    BeanUtils.copyProperties(employeeResourceWiseAccess, employeeResourceWiseAccessDto);
    Employee employee = entityValidationService.validateEmployee(employeeResourceWiseAccess.getEmployeeId());
    employeeResourceWiseAccessDto.setEmployeeName(employee.getFullName());
    employeeResourceWiseAccessDto.setResourceName(this
        .getResourceName(employeeResourceWiseAccessDto).getResourceName());

    return employeeResourceWiseAccessDto;

  }

  public EmployeeResourceWiseAccessDto getResourceName (EmployeeResourceWiseAccessDto itm){
    switch (itm.getResourceEnumKey()) {
      case BRANCH: {
        branchRepository.findById(itm.getResourceId()).ifPresent(branch -> {
          itm.setResourceName(branch.getName());
        });
        break;
      }
      case DEPARTMENT: {
        departmentRepository.findById(itm.getResourceId()).ifPresent(dept -> {
          itm.setResourceName(dept.getName());
        });
        break;
      }
      case EMPLOYEE: {
        employeeResourceWiseAccessRepository.findById(itm.getResourceId()).ifPresent(rwa -> {
          employeeRepository.findById(rwa.getEmployeeId()).ifPresent(emp -> {
            itm.setResourceName(emp.getFullName());
          });
        });
        break;
      }
      case ROOM: {
        roomRepository.findById(itm.getResourceId()).ifPresent(room -> {
          itm.setResourceName(room.getName());
        });
        break;
      }
      default: {
        itm.setResourceName(itm.getResourceId());
        break;
      }
    }
    return itm;
  }


}
