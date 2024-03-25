package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.EmployeeRoaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRoasterRepository extends JpaRepository<EmployeeRoaster, String> {
}
