package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.Department;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, String> {

    /*List<Department> findAllByStatus(Integer status);

    Page<Department> findAllByStatus(Integer status, Pageable pageable);*/
   
}
