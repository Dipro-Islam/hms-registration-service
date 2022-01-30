package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.PatientRegInfo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRegInfoRepository extends
        JpaRepository<PatientRegInfo, String>,
        QuerydslPredicateExecutor<PatientRegInfo> {
    
    /*Optional<PatientRegInfo> findByPatientUid(String uid);
    
    List<PatientRegInfo> findByPhoneNumber(String phoneNumber);

    List<PatientRegInfo> findByPhoneNumberIgnoreCaseContaining(String phoneNumber);

    Page<PatientRegInfo> findAll(Pageable pageable);*/
}
