package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.EmployeeDepartment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface EmployeeDepartmentRepository extends JpaRepository<EmployeeDepartment, String>,
  QuerydslPredicateExecutor<EmployeeDepartment> {

  List<EmployeeDepartment> findAllByEmployeeId(String employeeId);


}
