package co.egen.somch.registration.repository;

import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import co.egen.somch.registration.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, String> {

    Optional<Employee> findByIdAndEmployeeTypeEnumKey(String id, EmployeeTypeEnum employeeTypeEnumKey);

    Optional<Employee> findByUsername(String username);
    Optional<Employee> findByEmployeeNcId(String employeeNcId);

    Optional<Employee> findByEmailOfficial(String email);

    Optional<Employee> findByEmailOfficialAndForgetPasswordCode(String email, String forgetPasswordCode);

    List<Employee> findAllByIdInAndEnabledTrue(List<String> ids);

}
