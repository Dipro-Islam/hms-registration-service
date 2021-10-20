package com.egen.hsms.common.service;

import com.egen.hsms.common.controller.EmployeeController;
import com.egen.hsms.common.dto.FileInfoDto;
import com.egen.hsms.common.dto.PersonDto;
import com.egen.hsms.common.dto.ResourceBucketDto;
import com.egen.hsms.common.dto.ResourceBucketRequestDto;
import com.egen.hsms.common.entity.*;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.proxy.ResourceBucketServiceProxy;
import com.egen.hsms.common.repository.PersonRepository;
import com.egen.hsms.common.repository.ResourceBucketRepository;
import com.egen.hsms.utill.common.DateUtility;
import com.egen.hsms.utill.common.ObjectUtils;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.EntityManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PersonService {
    
    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);
    private final PersonRepository personRepository;
    private final EntityManager entityManager;
    private final ResourceBucketServiceProxy resourceBucketServiceProxy;
    private final ResourceBucketRepository resourceBucketRepository;
    
    @Autowired
    public PersonService(PersonRepository personRepository,
                         EntityManager entityManager,
                         ResourceBucketServiceProxy resourceBucketServiceProxy,
                         ResourceBucketRepository resourceBucketRepository) {
        this.personRepository = personRepository;
        this.entityManager = entityManager;
        this.resourceBucketServiceProxy = resourceBucketServiceProxy;
        this.resourceBucketRepository = resourceBucketRepository;
    }
    
    public void createPerson(PersonDto personDto) {
        if(Objects.isNull(personDto.getProfileImageFileId())){
            throw new RuntimeException("upload a profile image first");
        }
        Person person = new ModelMapper().map(personDto, Person.class);
        person.setStatus(ObjectUtils.requireNonNullElse(personDto.getStatus(), 1));
        personRepository.save(person);
    
        ResourceBucket resourceBucket= resourceBucketRepository.findByIdAndResourceBucketCategoryName(
            personDto.getProfileImageFileId(), ResourceCategoryConstants.EmployeeProfilePicture).get(0);
        resourceBucket.setFileStatus(ResourceStatusConstants.Saved);
        resourceBucketRepository.save(resourceBucket);
        
    }
    
    public PersonDto getPersonById(Long id) {
        Optional<Person> personOptional = personRepository.findById(id);
        
        if(!personOptional.isPresent()) {
            throw new NotFoundException(String.format("Person not found with id [%s]", id));
        }
        
        return personOptional.map(person -> getPersonDto(person) ).orElse(new PersonDto());
        
    }
    
    public void updatePerson(Long id, PersonDto personDto) {
        Optional<Person> personOptional = personRepository.findById(id);
        if(!personOptional.isPresent()) {
            throw new NotFoundException(String.format("Person not found with id [%s]", id));
        }
        personOptional.ifPresent(person -> {
            person = getPerson(personDto);
            personRepository.save(person);
        });
        
    }
    
    public void changePersonStatus(Long id) {
        
        Optional<Person> personOptional = personRepository.findById(id);
        
        if(!personOptional.isPresent()) {
            throw new NotFoundException(String.format("Person not found with id [%s]", id));
        }
        
        personOptional.ifPresent(person -> {
            person.setStatus(0);
            personRepository.save(person);
        });
    }
    
    
    public Page<PersonDto> getAllActiveEmployee(
        Integer serviceUnitId,
        String jobTitle,
        String jobType,
        String employeeType,
        Integer page,
        Integer size) {
        
        final QPerson person = QPerson.person;
        BooleanBuilder whereCondition = new BooleanBuilder();
        
        if (!Objects.isNull(serviceUnitId)) {
            whereCondition.and(person.serviceUnitId.eq(serviceUnitId));
        }
        if (!Objects.isNull(jobType)) {
            whereCondition.and(person.jobType.eq(jobType));
        }
        if (!Objects.isNull(jobTitle)) {
            whereCondition.and(person.jobTitle.eq(jobTitle));
        }
        if (!Objects.isNull(employeeType)) {
            whereCondition.and(person.employeeType.eq(employeeType));
        }
        
        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<Person> query = new JPAQuery<>(entityManager);
        query.from(person)
            .orderBy(person.id.desc())
            .where(whereCondition)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset());
        
        List<PersonDto> personDtoList = query.fetch().stream().map(pers -> {
            return getPersonDto(pers);
        }).collect(Collectors.toList());
        
        return new PageImpl<PersonDto>(personDtoList, pageable, query.fetchCount()) ;
    }
    
    
    
    public Person getPerson(PersonDto personDto){
        Person person = new ModelMapper().map(personDto, Person.class);
        person.setSalutation(ObjectUtils.defaultIfNull(personDto.getSalutation()));
        person.setFullName(ObjectUtils.defaultIfNull(personDto.getFullName()));
        person.setFatherName(ObjectUtils.defaultIfNull(personDto.getFatherName()));
        person.setMotherName(ObjectUtils.defaultIfNull(personDto.getMotherName()));
        person.setSpouseName(ObjectUtils.defaultIfNull(personDto.getSpouseName()));
        person.setGenderTxt(ObjectUtils.defaultIfNull(personDto.getGenderTxt()));
        person.setMaritalTxt(ObjectUtils.defaultIfNull(personDto.getMaritalTxt()));
        person.setDob(DateUtility.getDateOrNullElse(personDto.getDob()));
        person.setServiceUnitId(ObjectUtils.defaultIfNull(personDto.getServiceUnitId()));
        person.setJoinDate(DateUtility.getDateByPattern(personDto.getJoinDate(), "yyyy-MM-dd"));
        person.setJobTitle(ObjectUtils.defaultIfNull(personDto.getJobTitle()));
        person.setJobType(ObjectUtils.defaultIfNull(personDto.getJobType()));
        person.setEmployeeType(ObjectUtils.defaultIfNull(personDto.getEmployeeType()));
        person.setBloodGroup(ObjectUtils.defaultIfNull(personDto.getBloodGroup()));
        person.setReligion(ObjectUtils.defaultIfNull(personDto.getReligion()));
        person.setPhoneHome(ObjectUtils.defaultIfNull(personDto.getPhoneHome()));
        person.setPhoneMobile(ObjectUtils.defaultIfNull(personDto.getPhoneMobile()));
        person.setPhoneOffice(ObjectUtils.defaultIfNull(personDto.getPhoneOffice()));
        person.setNationality(ObjectUtils.defaultIfNull(personDto.getNationality()));
        person.setPresentAddress1(ObjectUtils.defaultIfNull(personDto.getPresentAddress1()));
        person.setPresentAddressDist(ObjectUtils.defaultIfNull(personDto.getPresentAddressDist()));
        person.setPermanentAddress1(ObjectUtils.defaultIfNull(personDto.getPermanentAddress1()));
        person.setPermanentAddressDistrict(ObjectUtils.defaultIfNull(personDto.getPermanentAddressDistrict()));
        person.setIpdConsultationFee(ObjectUtils.defaultIfNull(personDto.getIpdConsultationFee()));
        person.setDegree1(ObjectUtils.defaultIfNull(personDto.getDegree1()));
        person.setDegree2(ObjectUtils.defaultIfNull(personDto.getDegree2()));
        person.setDegree3(ObjectUtils.defaultIfNull(personDto.getDegree3()));
        person.setDegree4(ObjectUtils.defaultIfNull(personDto.getDegree4()));
        person.setEmailPersonal(ObjectUtils.defaultIfNull(personDto.getEmailPersonal()));
        person.setEmailOfficial(ObjectUtils.defaultIfNull(personDto.getEmailOfficial()));
        person.setPlaceOfBirth(ObjectUtils.defaultIfNull(personDto.getPlaceOfBirth()));
        person.setCardNo(ObjectUtils.defaultIfNull(personDto.getCardNo()));
        person.setStatus(ObjectUtils.requireNonNullElse(personDto.getStatus(),1));
        person.setProfileImageFileId(ObjectUtils.defaultIfNull(personDto.getProfileImageFileId()));
        return person;
    }
    
    
    public PersonDto getPersonDto(Person person){
        PersonDto personDto= new ModelMapper().map(person, PersonDto.class);
        personDto.setJoinDate(DateUtility.getDateStringByPattern(person.getJoinDate(), "dd/MM/yyyy"));
        return personDto;
    }
    
    public Integer employeeProfileImageSave(MultipartFile file) {
        ResourceBucketRequestDto resourceBucketRequestDto = new ResourceBucketRequestDto(
            ResourceCategoryConstants.EmployeeProfilePicture);
        ObjectMapper objectMapper = new ObjectMapper();
        String resourceBucketRequestDtoStr;
        try {
            resourceBucketRequestDtoStr = objectMapper.writeValueAsString(resourceBucketRequestDto);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("error");
        }
        
        ResponseEntity<?> o =  this.resourceBucketServiceProxy
            .employeeProfileImageSave(file, resourceBucketRequestDtoStr);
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
    
    public byte[] employeeProfileImageGet(Long employeeId) {
        
        ResourceBucket resourceBucket = resourceBucketRepository.findByEmployeeIdAndResourceBucketCategoryName(
            employeeId, ResourceCategoryConstants.PatientProfilePicture).get(0);
        if(Objects.nonNull(resourceBucket)){
            FileInfoDto fileInfoDto=new FileInfoDto(resourceBucket.getFileRootLocation(),
                            resourceBucket.getFileRelativeLocation(),
                            resourceBucket.getFileNameWithoutExt(),
                            resourceBucket.getFileExt(),
                            resourceBucket.getResourceBucketCategoryName(),
                            null);
            return this.resourceBucketServiceProxy.employeeProfileImageGet(fileInfoDto);
        }
        throw new NotFoundException("resource not found");
    }
    
}
