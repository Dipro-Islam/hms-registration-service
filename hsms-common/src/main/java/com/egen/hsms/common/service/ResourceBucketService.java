package com.egen.hsms.common.service;

import com.egen.hsms.common.controller.EmployeeController;
import com.egen.hsms.common.dto.FileInfoDto;
import com.egen.hsms.common.dto.ResourceBucketRequestDto;
import com.egen.hsms.common.entity.ResourceBucket;
import com.egen.hsms.common.entity.ResourceBucketCategory;
import com.egen.hsms.common.entity.ResourceCategoryConstants;
import com.egen.hsms.common.entity.ResourceStatusConstants;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.proxy.ResourceBucketServiceProxy;
import com.egen.hsms.common.repository.PersonRepository;
import com.egen.hsms.common.repository.ResourceBucketRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;

import java.math.BigInteger;
import java.util.LinkedHashMap;
import java.util.Objects;


@Service
@Transactional
@Slf4j
public class ResourceBucketService {
	
	private final EntityManager entityManager;
	private final ResourceBucketServiceProxy resourceBucketServiceProxy;
	private final ResourceBucketRepository resourceBucketRepository;
	
	@Autowired
	public ResourceBucketService(
		EntityManager entityManager,
		ResourceBucketServiceProxy resourceBucketServiceProxy,
		ResourceBucketRepository resourceBucketRepository) {
		this.entityManager = entityManager;
		this.resourceBucketServiceProxy = resourceBucketServiceProxy;
		this.resourceBucketRepository = resourceBucketRepository;
	}
	
	public BigInteger fileUpload(MultipartFile file, String type) {
		ObjectMapper objectMapper = new ObjectMapper();
		String resourceBucketRequestDtoStr;
		try {
			resourceBucketRequestDtoStr = objectMapper.writeValueAsString(new ResourceBucketRequestDto(type));
		} catch (JsonProcessingException e) {
			throw new RuntimeException("error");
		}
		
		log.info("Request to upload file request {}",file.getName());
		
		ResponseEntity<?> o =  this.resourceBucketServiceProxy.employeeProfileImageSave(file, resourceBucketRequestDtoStr);
		LinkedHashMap<String, Object> lhm = (LinkedHashMap<String, Object>)o.getBody();
		if((Boolean)lhm.get("Status")){
			FileInfoDto fileInfoDto = objectMapper.convertValue(lhm.get("Data"), FileInfoDto.class);
			ResourceBucket resourceBucket = new ResourceBucket();
			resourceBucket.setFileNameWithoutExt(fileInfoDto.getFileNameWithoutExt());
			resourceBucket.setFileExt(fileInfoDto.getFileExt());
			resourceBucket.setFileRootLocation(fileInfoDto.getFileRootPath());
			resourceBucket.setFileRelativeLocation(fileInfoDto.getFileRelativePath());
			resourceBucket.setFileStatus(ResourceStatusConstants.Draft);
			resourceBucket.setResourceBucketCategory(new ResourceBucketCategory(fileInfoDto.getFileCategory()));
			ResourceBucket resourceBucketSaved =resourceBucketRepository.save(resourceBucket);
			return resourceBucketSaved.getId();
		}else{
			throw new RuntimeException("error");
		}
	}
	
	public Boolean updateResourceBucket(BigInteger id, String type) {
		ResourceBucket resourceBucket= resourceBucketRepository.findFirstByIdAndResourceBucketCategoryName(id, type);
		resourceBucket.setFileStatus(ResourceStatusConstants.Saved);
		resourceBucketRepository.save(resourceBucket);
		return true;
	}
	
	public byte[] getFile(BigInteger id,String categoryName) {
		ResourceBucket resourceBucket = resourceBucketRepository
			.findFirstByIdAndResourceBucketCategoryName(id, categoryName);
		if(Objects.nonNull(resourceBucket)){
			FileInfoDto fileInfoDto=new FileInfoDto(resourceBucket.getFileRootLocation(),
			                                        resourceBucket.getFileRelativeLocation(),
			                                        resourceBucket.getFileNameWithoutExt(),
			                                        resourceBucket.getFileExt(),
			                                        resourceBucket.getResourceBucketCategoryName(),
			                                        null);
			System.out.println(fileInfoDto);
			return this.resourceBucketServiceProxy.employeeProfileImageGet(fileInfoDto);
		}
		throw new NotFoundException("resource not found");
	}
	
}
