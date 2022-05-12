package co.egen.somch.registration.repository;

import co.egen.somch.registration.entity.PatientRegDoc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;


@Repository
public interface PatientRegDocRepository
	extends JpaRepository<PatientRegDoc, String>, QuerydslPredicateExecutor<PatientRegDoc> {
	
}
