package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeRoasterDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.registration.controller.request_dto.EmployeeRoasterSearchDto;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.EmployeeRoasterRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.EmployeeRoasterPredicateService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static co.egen.somch.common.utill.TransformUtil.copyList;
import static co.egen.somch.common.utill.TransformUtil.copyProp;

@Service
@RequiredArgsConstructor
public class EmployeeRoasterService {
  private final EntityManager entityManager;
  private final EmployeeRoasterRepository employeeRoasterRepository;
  private final EntityValidationService entityValidationService;

  @org.springframework.transaction.annotation.Transactional
  public Boolean save(List<EmployeeRoasterDto> employeeRoasterDtoList) {
    if (CollectionUtils.isEmpty(employeeRoasterDtoList)) {
      throw new UserInformException("employee roaster info cannot be null");
    }
    employeeRoasterDtoList.stream().forEach(employeeRoasterDto -> {
      if (Objects.isNull(employeeRoasterDto.getEmployeeId())) {
        throw new UserInformException("employee info cannot be null");
      }
      if (Objects.isNull(employeeRoasterDto.getDepartmentId())) {
        throw new UserInformException("department info cannot be null");
      }
      if (Objects.isNull(employeeRoasterDto.getHrShiftId())) {
        throw new UserInformException("shift info cannot be null");
      }
      if (Objects.isNull(employeeRoasterDto.getFromDate())) {
        throw new UserInformException("from date cannot be null");
      }
      if (Objects.isNull(employeeRoasterDto.getToDate())) {
        throw new UserInformException("to date cannot be null");
      }
      if (Objects.isNull(employeeRoasterDto.getEnabled())) {
        throw new UserInformException("enable employee roaster info");
      }
    });

    List<EmployeeRoasterDto> prepareEmployeeRoasterDtoList = prepareEmployeeRoasterDtoList(employeeRoasterDtoList);

    List<EmployeeRoaster> employeeRoasterList = copyList(prepareEmployeeRoasterDtoList, EmployeeRoaster.class);
    employeeRoasterList.stream().forEach(employeeRoaster -> {
      employeeRoaster.setDepartment(Department.builder().id(employeeRoaster.getDepartmentId()).build());
      employeeRoaster.setEmployee(Employee.builder().id(employeeRoaster.getEmployeeId()).build());
      employeeRoaster.setHrShift(HrShift.builder().id(employeeRoaster.getHrShiftId()).build());
      employeeRoaster.setEnabled(true);
    });
    employeeRoasterRepository.saveAll(employeeRoasterList);
    return true;
  }

  @org.springframework.transaction.annotation.Transactional
  public List<EmployeeRoasterDto> prepareEmployeeRoasterDtoList(List<EmployeeRoasterDto> employeeRoasterDtoList) {
    List<EmployeeRoasterDto> resultantList = new ArrayList<>();
    employeeRoasterDtoList.stream().forEach(employeeRoasterDto -> {
      int daysBetween = Period.between(employeeRoasterDto.getFromDate(), employeeRoasterDto.getToDate()).getDays();
      for (int i = 0; i < daysBetween + 1; i++) {
        EmployeeRoasterDto roasterDto = EmployeeRoasterDto.builder()
                .id(employeeRoasterDto.getId())
                .departmentId(employeeRoasterDto.getDepartmentId())
                .departmentName(employeeRoasterDto.getDepartmentName())
                .wardId(employeeRoasterDto.getWardId())
                .wardName(employeeRoasterDto.getWardName())
                .employeeId(employeeRoasterDto.getEmployeeId())
                .employeeNcId(employeeRoasterDto.getEmployeeNcId())
                .employeeName(employeeRoasterDto.getEmployeeName())
                .designation(employeeRoasterDto.getDesignation())
                .hrShiftId(employeeRoasterDto.getHrShiftId())
                .hrShiftEnumKey(employeeRoasterDto.getHrShiftEnumKey())
                .hrShiftEnumValue(employeeRoasterDto.getHrShiftEnumValue())
//                .hrShiftName(employeeRoasterDto.getHrShiftName())
                .hrShiftShortName(employeeRoasterDto.getHrShiftShortName())
                .workingAreaId(employeeRoasterDto.getWorkingAreaId())
                .workingAreaName(employeeRoasterDto.getWorkingAreaName())
                .descriptionOfTaskId(employeeRoasterDto.getDescriptionOfTaskId())
                .descriptionOfTaskName(employeeRoasterDto.getDescriptionOfTaskName())
                .roasterDate(employeeRoasterDto.getFromDate().plusDays(i))
                .fromDate(employeeRoasterDto.getFromDate())
                .toDate(employeeRoasterDto.getToDate())
                .build();
        resultantList.add(roasterDto);
      }
    });
    return resultantList;
  }

  @org.springframework.transaction.annotation.Transactional
  public Boolean update(EmployeeRoasterDto employeeRoasterDto) {
    if (Objects.isNull(employeeRoasterDto)) {
      throw new UserInformException("employee roaster info cannot be null");
    }
    if (Objects.isNull(employeeRoasterDto.getEmployeeId())) {
      throw new UserInformException("employee info cannot be null");
    }
    if (Objects.isNull(employeeRoasterDto.getDepartmentId())) {
      throw new UserInformException("department info cannot be null");
    }
    if (Objects.isNull(employeeRoasterDto.getHrShiftId())) {
      throw new UserInformException("shift info cannot be null");
    }
    if (Objects.isNull(employeeRoasterDto.getFromDate())) {
      throw new UserInformException("from date cannot be null");
    }
    if (Objects.isNull(employeeRoasterDto.getToDate())) {
      throw new UserInformException("to date cannot be null");
    }

    EmployeeRoaster employeeRoaster = copyProp(employeeRoasterDto, EmployeeRoaster.class);
    employeeRoaster.setDepartment(Department.builder().id(employeeRoaster.getDepartmentId()).build());
    employeeRoaster.setEmployee(Employee.builder().id(employeeRoaster.getEmployeeId()).build());
    employeeRoaster.setHrShift(HrShift.builder().id(employeeRoaster.getHrShiftId()).build());
    employeeRoasterRepository.save(employeeRoaster);

    return true;
  }

  @org.springframework.transaction.annotation.Transactional
  public Page<EmployeeRoasterDto> search(EmployeeRoasterSearchDto searchDto) {
    Predicate predicate = EmployeeRoasterPredicateService.employeeRoasterPredicateSearch(searchDto);
    Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());

    final QEmployeeRoaster qEmployeeRoaster = QEmployeeRoaster.employeeRoaster;
    final JPAQuery<EmployeeRoaster> query = new JPAQuery<>(entityManager);
    List<EmployeeRoaster> employeeRoasterList = query.from(qEmployeeRoaster)
            .where(predicate)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset()).fetch();

    List<EmployeeRoasterDto> employeeRoasterDtoList = copyList(employeeRoasterList, EmployeeRoasterDto.class);
    return new PageImpl<>(employeeRoasterDtoList, pageable, query.fetchCount());
  }
}
