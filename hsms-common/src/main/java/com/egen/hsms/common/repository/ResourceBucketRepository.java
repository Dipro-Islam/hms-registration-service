package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.ResourceBucket;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.math.BigInteger;
import java.util.List;

@Repository
public interface ResourceBucketRepository extends JpaRepository<ResourceBucket, Long>,
	QuerydslPredicateExecutor<ResourceBucket> {
	
	Page<ResourceBucket> findAll(Pageable pageable);
	List<ResourceBucket> findByIdAndResourceBucketCategoryName(BigInteger id, String category);
	
}
