package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.Role;
import co.egen.somch.registration.entity.RoleApiInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleApiInfoRepository extends JpaRepository<RoleApiInfo, String>,
  QuerydslPredicateExecutor<RoleApiInfo> {

}
