package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.BranchEmployee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface BranchEmployeeRepository extends JpaRepository<BranchEmployee, String>,
    QuerydslPredicateExecutor<BranchEmployee> {

}
