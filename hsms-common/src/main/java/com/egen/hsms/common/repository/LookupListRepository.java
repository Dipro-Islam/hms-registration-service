package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.LookupList;
import com.egen.hsms.common.entity.QLookupList;
import com.querydsl.core.types.dsl.StringPath;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.stereotype.Repository;

@Repository
public interface LookupListRepository extends JpaRepository<LookupList, Long>,
        QuerydslPredicateExecutor<LookupList>, QuerydslBinderCustomizer<QLookupList> {

    @Override
    default void customize(QuerydslBindings bindings, QLookupList root) {
        bindings.bind(String.class).first((StringPath path, String value) -> path.containsIgnoreCase(value));
    }
}
