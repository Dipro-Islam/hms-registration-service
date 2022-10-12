package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.EmployeeAccess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeAccessRepository extends JpaRepository<EmployeeAccess, String>,
  QuerydslPredicateExecutor<EmployeeAccess> {

  List<EmployeeAccess> findByEnabledTrue();
}
