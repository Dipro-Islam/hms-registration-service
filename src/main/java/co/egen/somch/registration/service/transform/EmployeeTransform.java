package co.egen.somch.registration.service.transform;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.EmployeeWithPasswordDto;
import co.egen.somch.registration.external_api.dghs_employee.DghsEmployee;
import co.egen.somch.registration.entity.Employee;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class EmployeeTransform {

  public static Employee toEmployee(EmployeeWithPasswordDto employeeWithPasswordDto) {
    var employee = new Employee();
    BeanUtils.copyProperties(employeeWithPasswordDto, employee);
    return employee;
  }

  public static EmployeeDto toEmployeeDto(Employee employee) {
    var dto = new EmployeeDto();
    BeanUtils.copyProperties(employee, dto);
    return dto;
  }

  public static List<EmployeeDto> toEmployeeDtoList(List<Employee> list) {

    return list.parallelStream()
        .map(EmployeeTransform::toEmployeeDto)
        .collect(Collectors.toList());
  }

  public static Employee toEmployee(DghsEmployee dghsEmployee) {
    var employee = new Employee();
    employee.setEmployeeNcId(dghsEmployee.getCode());
    employee.setFullName(dghsEmployee.getName());
    employee.setDghsUrl(dghsEmployee.getUrl());
    employee.setDghsId(dghsEmployee.getId());
    employee.setDghsCode(dghsEmployee.getCode());
    employee.setDghsCode(dghsEmployee.getCode());
    employee.setDghsActive(dghsEmployee.getActive());
    employee.setDob(dghsEmployee.getBirthDate());
    employee.setGenderName(dghsEmployee.getGender());
    Optional.ofNullable(dghsEmployee.getOrganization()).ifPresent(organization -> {
      employee.setOrganizationReference(organization.getReference());
      employee.setOrganizationDisplay(organization.getDisplay());
      employee.setOrganizationCode(organization.getCode());
      employee.setOrganizationLatitude(String.valueOf(organization.getLatitude()));
      employee.setOrganizationLongitude(String.valueOf(organization.getLongitude()));
      employee.setOrganizationDivisionId(organization.getDivisionId());
      employee.setOrganizationDivisionName(organization.getDivisionName());
      employee.setOrganizationDistrictId(organization.getDistrictId());
      employee.setOrganizationDistrictName(organization.getDistrictName());
      employee.setOrganizationUpazilaId(organization.getUpazilaId());
      employee.setOrganizationUpazilaName(organization.getUpazilaName());
    });

    if(CollectionUtils.isNotEmpty(dghsEmployee.getIdentifiers())) {
      dghsEmployee.getIdentifiers().stream()
          .filter(itm -> itm.getSystem().equals("NationalId")).findFirst()
          .ifPresent(itm-> {
            employee.setNationalId(itm.getValue());
          });
    }
    if(CollectionUtils.isNotEmpty(dghsEmployee.getTelecom())) {
      dghsEmployee.getTelecom().stream()
          .filter(itm -> itm.getSystem().equals("phone")).findFirst()
          .ifPresent(itm-> {
            employee.setPhoneHome(itm.getValue());
          });
      dghsEmployee.getTelecom().stream()
          .filter(itm -> itm.getSystem().equals("email")).findFirst()
          .ifPresent(itm-> {
            employee.setEmailPersonal(itm.getValue());
          });
    }
    if(ObjectUtils.isNotEmpty(dghsEmployee.getAddress())) {
      employee.setDghsAddress(dghsEmployee.getAddress().getText());
    }
    if(ObjectUtils.isNotEmpty(dghsEmployee.getProperties())) {
      employee.setMaritalStatus(dghsEmployee.getProperties().getMaritalStatus());
      employee.setFreedomFighter(String.valueOf(dghsEmployee.getProperties().getFreedomFighter()));
      employee.setTribial(dghsEmployee.getProperties().getTribial());
      employee.setQualification(dghsEmployee.getProperties().getQualification());
      employee.setCategory(dghsEmployee.getProperties().getCategory());
      employee.setDiscipline(dghsEmployee.getProperties().getDiscipline());
      employee.setDepartment(dghsEmployee.getProperties().getDepartment());
      employee.setAttendanceid(dghsEmployee.getProperties().getAttendanceid());
      employee.setProfessionalDiscipline(dghsEmployee.getProperties().getProfessionalDiscipline());
      employee.setDesignation(dghsEmployee.getProperties().getDesignation());
      employee.setDesignationBdProfessionalCategory(dghsEmployee.getProperties().getDesignationBdProfessionalCategory());
      employee.setDesignationDiscipline(dghsEmployee.getProperties().getDesignationDiscipline());
//      employee.setMachineid(String.valueOf(dghsEmployee.getProperties().getMachineid()));
    }


    return employee;
  }
}
