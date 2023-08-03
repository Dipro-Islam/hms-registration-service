package co.egen.somch.registration.service.validator;

import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.Employee;
import co.egen.somch.registration.repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class DepartmentValidatorService {

  private final DepartmentRepository departmentRepository;

  public Department ifFoundByIdReturnElseThrow(String id) {
    Objects.requireNonNull(id);
    return departmentRepository.findById(id)
        .orElseThrow(()-> new IllegalArgumentException(String
            .format("Department not found with id [%s]", id)));
  }
}
