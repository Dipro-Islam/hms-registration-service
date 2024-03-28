package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.HrShift;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShiftRepository extends JpaRepository<HrShift, String> {
}
