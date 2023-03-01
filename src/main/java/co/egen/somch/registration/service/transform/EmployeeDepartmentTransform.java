package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.Employee;
import co.egen.somch.registration.entity.EmployeeDepartment;

import java.util.List;
import java.util.stream.Collectors;

public class EmployeeDepartmentTransform {

  public static EmployeeDepartment toEmployeeDepartment(Employee employee, Department department) {
    var entity = new EmployeeDepartment();
    entity.setEmployee(employee);
    entity.setDepartment(department);
    return entity;
  }

  public static List<EmployeeDepartment> toEmployeeDepartmentList(Employee employee, List<Department> list) {
    return list.stream()
        .map(itm-> EmployeeDepartmentTransform.toEmployeeDepartment(employee, itm))
        .collect(Collectors.toList());
  }
}
