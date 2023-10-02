package co.egen.somch.registration.service;

import co.egen.somch.common.dto.billing_service.DiscountAuthorityDto;
import co.egen.somch.common.dto.pharmacy_service.StoreDto;
import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessDto;
import co.egen.somch.common.dto.registration_service.ResourceWiseAccessEnumDto;
import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.registration.controller.request_dto.EmployeeResourceWiseAccessSearchDto;
import co.egen.somch.registration.dto.projection.EmployeeResourceWiseAccessProjection;
import co.egen.somch.registration.dto.projection.QEmployeeResourceWiseAccessProjection;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.proxy.billing_service.dto.DiscountAuthoritySearchDto;
import co.egen.somch.registration.proxy.billing_service.support.BillingSupport;
import co.egen.somch.registration.proxy.pharmacy_service.dto.StoreSearchDto;
import co.egen.somch.registration.proxy.pharmacy_service.support.PharmacySupport;
import co.egen.somch.registration.repository.*;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.EmployeeResourceWiseAccessPredicateService;
import co.egen.somch.registration.service.transform.EmployeeResourceWiseAccessTransformService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeResourceWiseAccessService {

  private final EntityManager entityManager;
  private final EmployeeResourceWiseAccessRepository employeeResourceWiseAccessRepository;
  private final EntityValidationService entityValidationService;
  private final EmployeeRepository employeeRepository;
  private final BranchRepository branchRepository;
  private final DepartmentRepository departmentRepository;
  private final RoomRepository roomRepository;
  private final PharmacySupport pharmacySupport;
  private final BillingSupport billingSupport;

  @Transactional
  public EmployeeResourceWiseAccessDto save(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    if (isDuplicateAccessForSave(employeeResourceWiseAccessDto)) {
      throw new UserInformException("Duplicate access found");
    }
    if (isDuplicateDefaultForSave(employeeResourceWiseAccessDto)) {
      throw new UserInformException("Default Duplicate found");
    }
    employeeResourceWiseAccessDto.getResourceWiseAccessEnumDtoList().forEach(e -> {
      EmployeeResourceWiseAccess employeeResourceWiseAccess = EmployeeResourceWiseAccessTransformService
        .mapEmployeeResourceWiseAccess(employeeResourceWiseAccessDto);
      employeeResourceWiseAccess.setEnabled(e.getEnabledForEmployeeResourceWiseAccessDto());
      employeeResourceWiseAccess.setResourceWiseAccessEnumKey(e.getResourceWiseAccessEnumKey());
      employeeResourceWiseAccess.setResourceWiseAccessEnumValue(e.getResourceWiseAccessEnumValue());
      employeeResourceWiseAccessRepository.save(employeeResourceWiseAccess);
    });
    return employeeResourceWiseAccessDto;
  }

  public Boolean isDuplicateAccessForSave(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
    final JPAQuery<EmployeeResourceWiseAccess> query = new JPAQuery<>(entityManager);
    var employeeResourceWiseAccessListFromDb = query.from(qEmployeeResourceWiseAccess)
      .where(qEmployeeResourceWiseAccess.employeeId.eq(employeeResourceWiseAccessDto.getEmployeeId())
        .and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(employeeResourceWiseAccessDto.getResourceEnumKey()))
      ).fetch();
    for (ResourceWiseAccessEnumDto resourceWiseAccessEnumDto : employeeResourceWiseAccessDto.getResourceWiseAccessEnumDtoList()) {
      for (EmployeeResourceWiseAccess employeeResourceWiseAccessFromDb : employeeResourceWiseAccessListFromDb) {

        if (resourceWiseAccessEnumDto.getResourceWiseAccessEnumKey().equals(employeeResourceWiseAccessFromDb.getResourceWiseAccessEnumKey())
          && employeeResourceWiseAccessFromDb.getResourceId().equals(employeeResourceWiseAccessDto.getResourceId())) {
          return true;
        }

      }
    }
    return false;
  }

  public Boolean isDuplicateDefaultForSave(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    /*QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
    final JPAQuery<EmployeeResourceWiseAccess> query = new JPAQuery<>(entityManager);
    var employeeResourceWiseAccessList = query.from(qEmployeeResourceWiseAccess)
      .where(qEmployeeResourceWiseAccess.employeeId.eq(employeeResourceWiseAccessDto.getEmployeeId())
        .and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(employeeResourceWiseAccessDto.getResourceEnumKey()))
      ).fetch();*/
    return false;
  }

  @Transactional
  public EmployeeResourceWiseAccessDto update(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {

    List<EmployeeResourceWiseAccess> employeeResourceWiseAccessListForSave = new ArrayList<>();
    List<EmployeeResourceWiseAccess> employeeResourceWiseAccessListForDelete = new ArrayList<>();

    //todo save korar age check koro already dept wise access ache kina

    employeeResourceWiseAccessDto.getResourceWiseAccessEnumDtoList().forEach(e -> {
      if (!e.getEmployeeResourceWiseAccessDtoId().startsWith("Temp###")
        && e.getEnabledForEmployeeResourceWiseAccessDto().equals(false)) {
        employeeResourceWiseAccessListForDelete.add(new EmployeeResourceWiseAccess(e.getEmployeeResourceWiseAccessDtoId()));
      }
      if (e.getEmployeeResourceWiseAccessDtoId().startsWith("Temp###")
        && e.getEnabledForEmployeeResourceWiseAccessDto().equals(true)) {
        employeeResourceWiseAccessListForSave.add(
          new EmployeeResourceWiseAccess()
            .setId(e.getEmployeeResourceWiseAccessDtoId())
            .setEmployeeId(employeeResourceWiseAccessDto.getEmployeeId())
            .setResourceId(employeeResourceWiseAccessDto.getResourceId())
            .setResourceEnumKey(employeeResourceWiseAccessDto.getResourceEnumKey())
            .setResourceEnumValue(employeeResourceWiseAccessDto.getResourceEnumValue())
            .setResourceWiseAccessEnumKey(e.getResourceWiseAccessEnumKey())
            .setResourceWiseAccessEnumValue(e.getResourceWiseAccessEnumValue())
            .setIsDefault(false)
        );
      }
    });

    if (isDuplicateAccessForUpdate(employeeResourceWiseAccessDto, employeeResourceWiseAccessListForSave)) {
      throw new UserInformException("Duplicate access found");
    }
    if (isDuplicateDefaultForUpdate(employeeResourceWiseAccessDto)) {
      throw new UserInformException("Default Duplicate found");
    }

   /* employeeResourceWiseAccessListForSave.forEach(e2 -> System.out.println(
      e2.getId() + e2.getEmployeeId() + e2.getResourceId() + e2.getResourceEnumKey()
        + e2.getResourceWiseAccessEnumKey() + e2.getIsDefault()));
    System.out.println("********************");
    employeeResourceWiseAccessListForDelete.forEach(e2 -> System.out.println(
      e2.getId() + e2.getEmployeeId() + e2.getResourceId() + e2.getResourceEnumKey()
        + e2.getResourceWiseAccessEnumKey() + e2.getIsDefault()));*/
    employeeResourceWiseAccessRepository.saveAll(employeeResourceWiseAccessListForSave);
    employeeResourceWiseAccessRepository.deleteAll(employeeResourceWiseAccessListForDelete);
    return employeeResourceWiseAccessDto;

  }


  public Boolean isDuplicateAccessForUpdate(
    EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto,
    List<EmployeeResourceWiseAccess> employeeResourceWiseAccessListForSave) {

    QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
    final JPAQuery<EmployeeResourceWiseAccess> query = new JPAQuery<>(entityManager);
    var employeeResourceWiseAccessListFromDb = query.from(qEmployeeResourceWiseAccess)
      .where(qEmployeeResourceWiseAccess.employeeId.eq(employeeResourceWiseAccessDto.getEmployeeId())
        .and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(employeeResourceWiseAccessDto.getResourceEnumKey()))
      ).fetch();
    for (EmployeeResourceWiseAccess employeeResourceWiseAccess : employeeResourceWiseAccessListForSave) {
      for (EmployeeResourceWiseAccess employeeResourceWiseAccessFromDb : employeeResourceWiseAccessListFromDb) {

        if (employeeResourceWiseAccessFromDb.getResourceWiseAccessEnumKey().equals(employeeResourceWiseAccess.getResourceWiseAccessEnumKey())
          && employeeResourceWiseAccessFromDb.getResourceId().equals(employeeResourceWiseAccessDto.getResourceId())) {
          return true;
        }

      }
    }
    return false;

  }

  public Boolean isDuplicateDefaultForUpdate(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    /*QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
    final JPAQuery<EmployeeResourceWiseAccess> query = new JPAQuery<>(entityManager);
    var employeeResourceWiseAccessList = query.from(qEmployeeResourceWiseAccess)
      .where(qEmployeeResourceWiseAccess.employeeId.eq(employeeResourceWiseAccessDto.getEmployeeId())
        .and(qEmployeeResourceWiseAccess.resourceEnumKey.eq(employeeResourceWiseAccessDto.getResourceEnumKey()))
      ).fetch();*/

    return false;
  }


  @Transactional
  public EmployeeResourceWiseAccessDto updateDefault(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    var t = employeeResourceWiseAccessRepository
      .findById(employeeResourceWiseAccessDto.getId())
      .orElseThrow(() -> new UserInformException("Not found"));
    t.setIsDefault(employeeResourceWiseAccessDto.getIsDefault());
    employeeResourceWiseAccessRepository.save(t);
    return employeeResourceWiseAccessDto;
  }

  @Transactional
  public EmployeeResourceWiseAccessDto delete(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    var t = employeeResourceWiseAccessRepository
      .findById(employeeResourceWiseAccessDto.getId()).orElseThrow(() -> new UserInformException("Not found"));
    employeeResourceWiseAccessRepository.delete(t);
    return employeeResourceWiseAccessDto;
  }


  //todo get all getResourceName by list
  public Page<EmployeeResourceWiseAccessDto> searchEmployeeResourceWiseAccessPage(EmployeeResourceWiseAccessSearchDto employeeResourceAccessSearchDto) {
    Predicate predicate = EmployeeResourceWiseAccessPredicateService.employeeResourceAccessSearch(employeeResourceAccessSearchDto);
    Pageable pageable = PageRequest.of(employeeResourceAccessSearchDto.getPage(), employeeResourceAccessSearchDto.getSize(),
      Sort.by("createdDate").descending());
    Page<EmployeeResourceWiseAccess> employeeResourceAccessPage = employeeResourceWiseAccessRepository.findAll(predicate, pageable);
    List<EmployeeResourceWiseAccessDto> employeeResourceAccessList = employeeResourceAccessPage.getContent().stream()
      .map(EmployeeResourceWiseAccessTransformService::mapEmployeeResourceWiseAccessDto)
      .collect(Collectors.toList());
    setResourceName(employeeResourceAccessList);
    return new PageImpl<>(employeeResourceAccessList, pageable, employeeResourceAccessPage.getTotalElements());
  }

  public List<EmployeeResourceWiseAccessDto> setResourceName(List<EmployeeResourceWiseAccessDto> employeeResourceAccessList) {

    List<String> hospitalIdList = getResourceIdListByResourceEnum(employeeResourceAccessList, ResourceEnum.HOSPITAL);
    List<String> branchIdList = getResourceIdListByResourceEnum(employeeResourceAccessList, ResourceEnum.BRANCH);
    List<String> departmentIdList = getResourceIdListByResourceEnum(employeeResourceAccessList, ResourceEnum.DEPARTMENT);
    List<String> roomIdList = getResourceIdListByResourceEnum(employeeResourceAccessList, ResourceEnum.ROOM);
    List<String> storeIdList = getResourceIdListByResourceEnum(employeeResourceAccessList, ResourceEnum.STORE);
    List<String> employeeIdList = getResourceIdListByResourceEnum(employeeResourceAccessList, ResourceEnum.EMPLOYEE);
    List<String> discountIdList = getResourceIdListByResourceEnum(employeeResourceAccessList, ResourceEnum.DISCOUNT);

    CompletableFuture<List<Branch>> branchFuture = CompletableFuture
      .supplyAsync(() -> branchRepository.findAllByIdInAndEnabledTrue(branchIdList));
    CompletableFuture<List<Department>> departmentFuture = CompletableFuture
      .supplyAsync(() -> departmentRepository.findAllByIdInAndEnabledTrue(departmentIdList));
    CompletableFuture<List<Room>> roomFuture = CompletableFuture
      .supplyAsync(() -> roomRepository.findAllByIdInAndEnabledTrue(roomIdList));
    CompletableFuture<List<StoreDto>> storeFuture = CompletableFuture
      .supplyAsync(() -> pharmacySupport
        .search(StoreSearchDto.builder().idList(storeIdList).build()));
    CompletableFuture<List<Employee>> employeeFuture = CompletableFuture
      .supplyAsync(() -> employeeRepository.findAllByIdInAndEnabledTrue(employeeIdList));
    CompletableFuture<List<DiscountAuthorityDto>> discountFuture = CompletableFuture
      .supplyAsync(() -> billingSupport
        .searchDiscountAuthority(DiscountAuthoritySearchDto.builder().idList(discountIdList).build()));

    CompletableFuture.allOf(branchFuture, departmentFuture, roomFuture, storeFuture, employeeFuture, discountFuture).join();

    try {
      Map<String, String> branchNameMap = branchFuture.get().stream()
        .collect(Collectors.toMap(itm -> itm.getId(), itm -> itm.getName()));
      Map<String, String> departmentNameMap = departmentFuture.get().stream()
        .collect(Collectors.toMap(itm -> itm.getId(), itm -> itm.getName()));
      Map<String, String> roomMap = roomFuture.get().stream()
        .collect(Collectors.toMap(itm -> itm.getId(), itm -> itm.getName()));
      Map<String, String> storeMap = storeFuture.get().stream()
        .collect(Collectors.toMap(itm -> itm.getId(), itm -> itm.getStoreName()));
      Map<String, String> employeeMap = employeeFuture.get().stream()
        .collect(Collectors.toMap(itm -> itm.getId(), itm -> itm.getFullName()));
      Map<String, String> discountMap = discountFuture.get().stream()
        .collect(Collectors.toMap(itm -> itm.getId(), itm -> itm.getDiscountAuthorityName()));

      employeeResourceAccessList.parallelStream().forEachOrdered(employeeResourceWiseAccessDto -> {
        switch (employeeResourceWiseAccessDto.getResourceEnumKey()) {
          case BRANCH: {
            employeeResourceWiseAccessDto.setResourceName(branchNameMap.get(employeeResourceWiseAccessDto.getResourceId()));
            break;
          }
          case DEPARTMENT: {
            employeeResourceWiseAccessDto.setResourceName(departmentNameMap.get(employeeResourceWiseAccessDto.getResourceId()));
            break;
          }
          case EMPLOYEE: {
            employeeResourceWiseAccessDto.setResourceName(employeeMap.get(employeeResourceWiseAccessDto.getResourceId()));
            break;
          }
          case ROOM: {
            employeeResourceWiseAccessDto.setResourceName(roomMap.get(employeeResourceWiseAccessDto.getResourceId()));
            break;
          }
          case STORE: {
            employeeResourceWiseAccessDto.setResourceName(storeMap.get(employeeResourceWiseAccessDto.getResourceId()));
            break;
          }
          case DISCOUNT: {
            employeeResourceWiseAccessDto.setResourceName(discountMap.get(employeeResourceWiseAccessDto.getResourceId()));
            break;
          }
          default: {
            employeeResourceWiseAccessDto.setResourceName(employeeResourceWiseAccessDto.getResourceId());
            break;
          }
        }
      });

    } catch (Exception e) {
      e.printStackTrace();
    }

    return employeeResourceAccessList;
  }

  public List<String> getResourceIdListByResourceEnum(List<EmployeeResourceWiseAccessDto> accessList, ResourceEnum resourceEnum) {
    return accessList.stream()
      .filter(itm -> itm.getResourceEnumKey().equals(resourceEnum))
      .map(itm -> itm.getResourceId()).collect(Collectors.toList());
  }

  //todo get all getResourceName by list
  public Page<EmployeeResourceWiseAccessDto> searchEmployeeResourceWiseAccessList(EmployeeResourceWiseAccessSearchDto employeeResourceAccessSearchDto) {
    Predicate predicate = EmployeeResourceWiseAccessPredicateService.employeeResourceAccessSearch(employeeResourceAccessSearchDto);
    Iterable<EmployeeResourceWiseAccess> employeeResourceWiseAccessIterable = employeeResourceWiseAccessRepository.findAll(predicate);
    List<EmployeeResourceWiseAccessDto> employeeResourceWiseAccessDtoList = StreamSupport
      .stream(employeeResourceWiseAccessIterable.spliterator(), true)
      .collect(Collectors.toList()).stream()
      .map(EmployeeResourceWiseAccessTransformService::mapEmployeeResourceWiseAccessDto)
      .map(this::getResourceName).collect(Collectors.toList());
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
      projectionList = query.select(new QEmployeeResourceWiseAccessProjection(
          qEmployeeResourceWiseAccess.id,
          qEmployee.id,
          qEmployee.fullName,
          qEmployee.username,
          qEmployee.employeeNcId,
          qEmployee.fullName,
          qEmployee.emailOfficial,
          qEmployeeResourceWiseAccess.resourceEnumKey,
          qEmployeeResourceWiseAccess.resourceEnumValue,
          qBranch.id,
          qBranch.name,
          qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey,
          qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue,
          qEmployeeResourceWiseAccess.isDefault,
          qEmployeeResourceWiseAccess.enabled))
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
          qEmployee.id,
          qEmployee.fullName,
          qEmployee.username,
          qEmployee.employeeNcId,
          qEmployee.fullName,
          qEmployee.emailOfficial,
          qEmployeeResourceWiseAccess.resourceEnumKey,
          qEmployeeResourceWiseAccess.resourceEnumValue,
          qDepartment.id,
          qDepartment.name,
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
          qEmployee.id,
          qEmployee.fullName,
          qEmployee.username,
          qEmployee.employeeNcId,
          qEmployee.fullName,
          qEmployee.emailOfficial,
          qEmployeeResourceWiseAccess.resourceEnumKey,
          qEmployeeResourceWiseAccess.resourceEnumValue,
          qRoom.id,
          qRoom.name,
          qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey,
          qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue,
          qEmployeeResourceWiseAccess.isDefault,
          qEmployeeResourceWiseAccess.enabled))
        .fetch();
    } else if (searchDto.getResourceEnumKey().equals(ResourceEnum.STORE)) {

      query.from(qEmployeeResourceWiseAccess)
        .leftJoin(qEmployee).on(qEmployeeResourceWiseAccess.employeeId.eq(qEmployee.id))
        //.leftJoin(qDepartment).on(qEmployeeResourceWiseAccess.resourceId.eq(qDepartment.id))
        .where(predicate)
        .orderBy()
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset());
      projectionList = query.select(new QEmployeeResourceWiseAccessProjection(
          qEmployeeResourceWiseAccess.id,
          qEmployee.id,
          qEmployee.fullName,
          qEmployee.username,
          qEmployee.employeeNcId,
          qEmployee.fullName,
          qEmployee.emailOfficial,
          qEmployeeResourceWiseAccess.resourceEnumKey,
          qEmployeeResourceWiseAccess.resourceEnumValue,
          qEmployeeResourceWiseAccess.resourceId,
          qEmployeeResourceWiseAccess.resourceName,
          qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey,
          qEmployeeResourceWiseAccess.resourceWiseAccessEnumValue,
          qEmployeeResourceWiseAccess.isDefault,
          qEmployeeResourceWiseAccess.enabled))
        .fetch();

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

  public EmployeeResourceWiseAccessDto storeAccessSave(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {

    if (entityValidationService.validateDuplicateResourceWiseAccess(employeeResourceWiseAccessDto)) {
      throw new UserInformException("Store access already given !!!!");
    }

    EmployeeResourceWiseAccess employeeResourceWiseAccess = EmployeeResourceWiseAccessTransformService
      .mapEmployeeResourceWiseAccess(employeeResourceWiseAccessDto);
    employeeResourceWiseAccess.setEnabled(employeeResourceWiseAccessDto.getEnabled());
    employeeResourceWiseAccessRepository.save(employeeResourceWiseAccess);

    BeanUtils.copyProperties(employeeResourceWiseAccess, employeeResourceWiseAccessDto);
    return employeeResourceWiseAccessDto;
  }

  public EmployeeResourceWiseAccessDto storeAccessUpdate(EmployeeResourceWiseAccessDto accessDto) {

    List<EmployeeResourceWiseAccess> accessList = employeeResourceWiseAccessRepository
        .findAllByEmployeeIdAndResourceEnumKeyAndResourceIdAndEnabledTrue
            (accessDto.getEmployeeId(), ResourceEnum.STORE, accessDto.getResourceId());

    Map<ResourceWiseAccessEnum, EmployeeResourceWiseAccess> accessMap = accessList.stream()
        .collect(Collectors.toMap(EmployeeResourceWiseAccess::getResourceWiseAccessEnumKey, itm-> itm));

    List<ResourceWiseAccessEnum> newAcessEnumList = accessDto.getResourceWiseAccessEnumDtoList()
        .stream()
        .map(ResourceWiseAccessEnumDto::getResourceWiseAccessEnumKey)
        .filter(resourceWiseAccessEnumKey -> !accessMap.containsKey(resourceWiseAccessEnumKey))
        .collect(Collectors.toList());

    Map<ResourceWiseAccessEnum, ResourceWiseAccessEnum> accessDtoMap = accessDto.getResourceWiseAccessEnumDtoList()
        .stream()
        .collect(Collectors.toMap(ResourceWiseAccessEnumDto::getResourceWiseAccessEnumKey,
            ResourceWiseAccessEnumDto::getResourceWiseAccessEnumKey));

    List<EmployeeResourceWiseAccess> unselectedAccessList = accessList.stream()
        .filter(itm-> !accessDtoMap.containsKey(itm.getResourceWiseAccessEnumKey()))
        .collect(Collectors.toList());

    List<EmployeeResourceWiseAccess>  newAccessList = EmployeeResourceWiseAccessTransformService
        .toEmployeeResourceWiseAccessList(accessDto, newAcessEnumList);

    employeeResourceWiseAccessRepository.saveAll(newAccessList);
    employeeResourceWiseAccessRepository.deleteAll(unselectedAccessList);

    return accessDto;
  }

  public EmployeeResourceWiseAccessDto authorityTransferSave(EmployeeResourceWiseAccessDto
                                                               employeeResourceWiseAccessDto) {

    if (isDuplicateAuthorityTransferExists(employeeResourceWiseAccessDto)) {
      throw new UserInformException(String
        .format("Duplicate authority transfer exists for employeeId: [%s], resourceenumkey: [%s], resourceId: [%s], resourceWiseAccessEnumKey: [%s]",
          employeeResourceWiseAccessDto.getEmployeeId(),
          employeeResourceWiseAccessDto.getResourceEnumKey(),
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

  public EmployeeResourceWiseAccessDto authorityTransferUpdate(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {

    EmployeeResourceWiseAccess employeeResourceWiseAccess = entityValidationService
      .validateEmployeeResourceWiseAccess(employeeResourceWiseAccessDto.getId());
    BeanUtils.copyProperties(employeeResourceWiseAccessDto, employeeResourceWiseAccess);

    employeeResourceWiseAccessRepository.findById(employeeResourceWiseAccessDto.getResourceId())
      .ifPresent(itm -> {
        employeeResourceWiseAccess.setResourceEnumKey(ResourceEnum.EMPLOYEE);
        employeeResourceWiseAccess.setResourceEnumValue(ResourceEnum.EMPLOYEE.getValue());
        employeeResourceWiseAccess.setResourceWiseAccessEnumKey(itm.getResourceWiseAccessEnumKey());
        employeeResourceWiseAccess.setResourceWiseAccessEnumValue(itm.getResourceWiseAccessEnumValue());
      });

    employeeResourceWiseAccess.setEnabled(employeeResourceWiseAccessDto.getEnabled());
    employeeResourceWiseAccessRepository.save(employeeResourceWiseAccess);

    BeanUtils.copyProperties(employeeResourceWiseAccess, employeeResourceWiseAccessDto);

    return employeeResourceWiseAccessDto;
  }

  public EmployeeResourceWiseAccessDto getResourceWiseAccessInfo(String id) {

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

  public EmployeeResourceWiseAccessDto getResourceName(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    switch (employeeResourceWiseAccessDto.getResourceEnumKey()) {
      case BRANCH: {
        branchRepository.findById(employeeResourceWiseAccessDto.getResourceId()).ifPresent(branch -> {
          employeeResourceWiseAccessDto.setResourceName(branch.getName());
        });
        break;
      }
      case DEPARTMENT: {
        departmentRepository.findById(employeeResourceWiseAccessDto.getResourceId()).ifPresent(dept -> {
          employeeResourceWiseAccessDto.setResourceName(dept.getName());
        });
        break;
      }
      case EMPLOYEE: {
        employeeResourceWiseAccessRepository.findById(employeeResourceWiseAccessDto.getResourceId()).ifPresent(rwa -> {
          employeeRepository.findById(rwa.getEmployeeId()).ifPresent(emp -> {
            employeeResourceWiseAccessDto.setResourceName(emp.getFullName());
          });
        });
        break;
      }
      case ROOM: {
        roomRepository.findById(employeeResourceWiseAccessDto.getResourceId()).ifPresent(room -> {
          employeeResourceWiseAccessDto.setResourceName(room.getName());
        });
        break;
      }
      case STORE: {
        StoreDto storeDto = pharmacySupport.search(StoreSearchDto.builder().id(employeeResourceWiseAccessDto.getResourceId()).build()).stream()
          .findFirst()
          .orElseThrow(() -> new UserInformException(String
            .format("Store not found with id [%s]", employeeResourceWiseAccessDto.getResourceId())));
        employeeResourceWiseAccessDto.setResourceName(storeDto.getStoreName());
        break;
      }
      case DISCOUNT: {
        DiscountAuthorityDto discountAuthorityDto = billingSupport
          .searchDiscountAuthority(DiscountAuthoritySearchDto.builder().id(employeeResourceWiseAccessDto.getResourceId()).build())
          .stream().findFirst().orElseThrow();
        employeeResourceWiseAccessDto.setResourceName(discountAuthorityDto.getDiscountAuthorityName());
        break;
      }
      default:
        employeeResourceWiseAccessDto.setResourceName(employeeResourceWiseAccessDto.getResourceId());
        break;
    }
    return employeeResourceWiseAccessDto;
  }

  public boolean isDuplicateAuthorityTransferExists(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    Predicate predicate = EmployeeResourceWiseAccessPredicateService
      .duplicateAuthorityTransfer(employeeResourceWiseAccessDto);
    return employeeResourceWiseAccessRepository.exists(predicate);
  }


}
