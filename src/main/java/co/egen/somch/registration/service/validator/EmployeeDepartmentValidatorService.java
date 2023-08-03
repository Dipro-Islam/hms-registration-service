package co.egen.somch.registration.service.validator;

import co.egen.somch.registration.entity.Employee;
import co.egen.somch.registration.entity.EmployeeDepartment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeDepartmentValidatorService {

  private final DepartmentValidatorService departmentValidatorService;


  public List<EmployeeDepartment> validateAndReturnEmployeeDepartmentList(List<String> list,
                                                                          Employee employee) {
    return list.parallelStream()
        .map(itm -> {
          var entity = new EmployeeDepartment();
          entity.setDepartment(departmentValidatorService.ifFoundByIdReturnElseThrow(itm));
          entity.setEmployee(employee);
          return entity;
        }).collect(Collectors.toList());

  }
}
