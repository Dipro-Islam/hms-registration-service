package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface BranchRepository extends JpaRepository<Branch, String>,
    QuerydslPredicateExecutor<Branch> {

}
