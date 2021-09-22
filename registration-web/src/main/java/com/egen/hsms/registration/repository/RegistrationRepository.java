package com.egen.hsms.registration.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.stereotype.Repository;

import com.egen.hsms.registration.entity.QRegistration;
import com.egen.hsms.registration.entity.Registration;
import com.querydsl.core.types.dsl.StringPath;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA repository for the {@link Registration} entity.
 */
@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long>, QuerydslPredicateExecutor<Registration>, QuerydslBinderCustomizer<QRegistration> {

    @Override
    default void customize(QuerydslBindings bindings, QRegistration root) {
        bindings.bind(String.class).first((StringPath path, String value) -> path.containsIgnoreCase(value));
    }


    Optional<Registration> findByPatientUid(String uid);
    List<Registration> findByMobile1OrMobile2OrPhoneTnt(String mobile1, String mobile2, String phoneTnt);

    List<Registration> findByMobile1IgnoreCaseContaining(String mobile1);

    Page<Registration> findAll(Pageable pageable);
}
