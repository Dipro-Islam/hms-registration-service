package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.PatientAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientAccountRepository extends JpaRepository<PatientAccount, String>{

}
