package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, String> {

    //List<Employee> findAllByStatus(Integer id);
}
