package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.registration.controller.request_dto.EmployeeSearchDto;
import co.egen.somch.registration.entity.Employee;
import co.egen.somch.registration.external_api.dghs_employee.DghsEmployee;
import co.egen.somch.registration.repository.EmployeeRepository;
import co.egen.somch.registration.service.transform.EmployeeTransform;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class DghsEmployeeService {

  private final DghsEmployeeApiService dghsEmployeeApiService;
  private final EmployeeRepository employeeRepository;

  public EmployeeDto getDghsEmployeeById(String id) {
    DghsEmployee dghsEmployee = dghsEmployeeApiService.getDghsEmployeeById(id);
    Employee employee = EmployeeTransform.toEmployee(dghsEmployee);
    return EmployeeTransform.toEmployeeDto(employee);
  }

  public List<EmployeeDto> getDghsEmployeeList(Map<String, String> allParams) {
    List<DghsEmployee> dghsEmployeeList = dghsEmployeeApiService.getDghsEmployeeList(allParams);
    List<Employee> employeeList = dghsEmployeeList.stream()
      .map(EmployeeTransform::toEmployee)
      .collect(Collectors.toList());
    return EmployeeTransform.toEmployeeDtoList(employeeList);
  }

  public EmployeeDto saveEmployee(DghsEmployee dghsEmployee) {
    Employee employee = EmployeeTransform.toEmployee(dghsEmployee);
    employeeRepository.save(employee);
    return EmployeeTransform.toEmployeeDto(employee);
  }

  public EmployeeDto updateEmployee(DghsEmployee dghsEmployee) {

    Optional<Employee> employeeOptional = employeeRepository.findByEmployeeNcId(dghsEmployee.getCode());

    employeeOptional.ifPresent(employee-> {
      Employee oldRecord = EmployeeTransform.toEmployee(dghsEmployee);
      BeanUtils.copyProperties(employee, oldRecord);
      employeeRepository.save(oldRecord);
    });

    return EmployeeTransform.toEmployeeDto(employeeOptional.get());
  }

  public void updateAll() {

    int offset = 0;

    Map<String,String> map = new HashMap<>();
    map.put("limit","200");
    map.put("facility_code","10002194");

    boolean isFoundRecord = true;

    List<DghsEmployee> dghsEmployeeList = new ArrayList<>();
    while(isFoundRecord) {
      map.put("offset", ""+offset);
      var tempEmployeeList = dghsEmployeeApiService.getDghsEmployeeList(map);
      if(CollectionUtils.isEmpty(tempEmployeeList)) {
        isFoundRecord = false;
      }
      dghsEmployeeList.addAll(tempEmployeeList);
      offset ++;
      log.info("Counting offset ............ {}", offset);
    }

//    List<DghsEmployee> sortedList = dghsEmployeeList.stream()
//      .filter(itm-> Objects.nonNull(itm.getCode()))
//      .sorted(Comparator.comparing(DghsEmployee::getCode))
//      .peek(itm-> System.out.println(String.format("Code: [%s], name: [%s]", itm.getCode(), itm.getName())))
//        .collect(Collectors.toList());

    log.info("Total count: {}", dghsEmployeeList.size());

    Map<String, DghsEmployee> dghsEmployeeMap = dghsEmployeeList.stream()
      .filter(itm-> Objects.nonNull(itm.getCode()))
      .collect(Collectors.toMap(DghsEmployee::getCode, itm-> itm, (a1, a2) -> a1));

    log.info("Total Unique Found: {}", dghsEmployeeMap.size());

    Map<String, Employee> employeeMap = employeeRepository.findAll().stream()
      .collect(Collectors.toMap(Employee::getEmployeeNcId, itm-> itm, (a1, a2) -> a1));

    dghsEmployeeMap.entrySet().forEach(itm-> {
      if(employeeMap.containsKey(itm.getKey())) {
        // update
        this.updateEmployee(dghsEmployeeMap.get(itm.getKey()));
      } else {
        // save
        this.saveEmployee(dghsEmployeeMap.get(itm.getKey()));
      }
    });

  }

  public EmployeeDto updateDghsSingleEmployeeInfo(EmployeeSearchDto searchDto) {

    Optional<Employee> employeeOptional = employeeRepository
      .findByEmployeeNcId(searchDto.getEmployeeNcId());

    DghsEmployee dghsEmployee;
    EmployeeDto employeeDto;

    if(employeeOptional.isPresent()) {
      dghsEmployee = dghsEmployeeApiService.getDghsEmployeeById(searchDto.getEmployeeNcId());
      employeeOptional.ifPresent(employee-> {
        Employee oldRecord = EmployeeTransform.toEmployee(dghsEmployee);
        oldRecord.setId(employee.getId());
        BeanUtils.copyProperties(oldRecord, employee);
        employeeRepository.save(oldRecord);
      });

      return this.updateEmployee(dghsEmployee);
    }

    dghsEmployee = dghsEmployeeApiService.getDghsEmployeeById(searchDto.getEmployeeNcId());
    employeeDto = this.saveEmployee(dghsEmployee);

    return employeeDto;
  }

}
