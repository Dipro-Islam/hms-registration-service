package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.UserBasicInformationDTO;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.common.utill.ObjectUtils;
import co.egen.somch.registration.constant.ResourceCategoryConstant;
import co.egen.somch.registration.controller.EmployeeController;
import co.egen.somch.registration.dto.EmployeeDto;
import co.egen.somch.registration.entity.Employee;
import co.egen.somch.registration.entity.QEmployee;
import co.egen.somch.registration.proxy.ResourceBucketServiceProxy;
import co.egen.somch.registration.repository.EmployeeRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import javax.persistence.EntityManager;
import java.math.BigInteger;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EntityManager entityManager;
    
    @Autowired
    public EmployeeService(
        EmployeeRepository employeeRepository,
        EntityManager entityManager) {
        this.employeeRepository = employeeRepository;
        this.entityManager = entityManager;
    }
    
    public void saveEmployee(EmployeeDto employeeDto) {
        if(Objects.isNull(employeeDto.getProfileImageFileId())){
            throw new RuntimeException("upload a profile image first");
        }
        Employee employee = new ModelMapper().map(employeeDto, Employee.class);
        employee.setStatus(ObjectUtils.requireNonNullElse(employeeDto.getStatus(), 1));
        employeeRepository.save(employee);

    }

    public String createNewUser(EmployeeDto employeeDto) {
        UserBasicInformationDTO basicInformation = new UserBasicInformationDTO();
        return null;
    }
    
    public EmployeeDto getPersonById(String id) {
        Optional<Employee> personOptional = employeeRepository.findById(id);
        if(!personOptional.isPresent()) {
            throw new NotFoundException(String.format("Employee not found with id [%s]", id));
        }
        return personOptional.map(employee -> getPersonDto(employee) ).orElse(new EmployeeDto());
        
    }
    
    public void updatePerson(String id, EmployeeDto employeeDto) {
        Optional<Employee> personOptional = employeeRepository.findById(id);
        if(!personOptional.isPresent()) {
            throw new NotFoundException(String.format("Employee not found with id [%s]", id));
        }
        personOptional.ifPresent(employee -> {
            employee = getPerson(employeeDto);
            employeeRepository.save(employee);
        });
    }
    
    public void changePersonStatus(String id) {
        Optional<Employee> personOptional = employeeRepository.findById(id);
        if(!personOptional.isPresent()) {
            throw new NotFoundException(String.format("Employee not found with id [%s]", id));
        }
        personOptional.ifPresent(employee -> {
            employee.setStatus(0);
            employeeRepository.save(employee);
        });
    }
    
    public Page<EmployeeDto> getAllActiveEmployee(
        Integer serviceUnitId,
        String jobTitle,
        String jobType,
        String employeeType,
        Integer page,
        Integer size) {
        final QEmployee qEmployee = QEmployee.employee;
        BooleanBuilder whereCondition = new BooleanBuilder();
        if (!Objects.isNull(jobType)) {
            whereCondition.and(qEmployee.jobType.eq(jobType));
        }
        if (!Objects.isNull(jobTitle)) {
            whereCondition.and(qEmployee.jobTitle.eq(jobTitle));
        }
        if (!Objects.isNull(employeeType)) {
            whereCondition.and(qEmployee.employeeType.eq(employeeType));
        }
        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<Employee> query = new JPAQuery<>(entityManager);
        query.from(qEmployee)
            .orderBy(qEmployee.id.desc())
            .where(whereCondition)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset());
        
        List<EmployeeDto> employeeDtoList = query.fetch().stream().map(pers -> {
            return getPersonDto(pers);
        }).collect(Collectors.toList());
        
        return new PageImpl<EmployeeDto>(employeeDtoList, pageable, query.fetchCount()) ;
    }
    
    public Employee getPerson(EmployeeDto employeeDto){
        Employee employee = new ModelMapper().map(employeeDto, Employee.class);
        employee.setSalutation(ObjectUtils.defaultIfNull(employeeDto.getSalutation()));
        employee.setFullName(ObjectUtils.defaultIfNull(employeeDto.getFullName()));
        employee.setFatherName(ObjectUtils.defaultIfNull(employeeDto.getFatherName()));
        employee.setMotherName(ObjectUtils.defaultIfNull(employeeDto.getMotherName()));
        employee.setSpouseName(ObjectUtils.defaultIfNull(employeeDto.getSpouseName()));
        employee.setGenderName(ObjectUtils.defaultIfNull(employeeDto.getGenderTxt()));
        employee.setMaritalTxt(ObjectUtils.defaultIfNull(employeeDto.getMaritalTxt()));
        employee.setDob(DateUtility.getDateOrNullElse(employeeDto.getDob()));
        employee.setJoinDate(DateUtility.getDateByPattern(employeeDto.getJoinDate(), "yyyy-MM-dd"));
        employee.setJobTitle(ObjectUtils.defaultIfNull(employeeDto.getJobTitle()));
        employee.setJobType(ObjectUtils.defaultIfNull(employeeDto.getJobType()));
        employee.setEmployeeType(ObjectUtils.defaultIfNull(employeeDto.getEmployeeType()));
        employee.setBloodGroup(ObjectUtils.defaultIfNull(employeeDto.getBloodGroup()));
        employee.setReligion(ObjectUtils.defaultIfNull(employeeDto.getReligion()));
        employee.setPhoneHome(ObjectUtils.defaultIfNull(employeeDto.getPhoneHome()));
        employee.setPhoneMobile(ObjectUtils.defaultIfNull(employeeDto.getPhoneMobile()));
        employee.setPhoneOffice(ObjectUtils.defaultIfNull(employeeDto.getPhoneOffice()));
        employee.setNationality(ObjectUtils.defaultIfNull(employeeDto.getNationality()));
        employee.setPresentAddress1(ObjectUtils.defaultIfNull(employeeDto.getPresentAddress1()));
        employee.setPresentAddressDist(ObjectUtils.defaultIfNull(employeeDto.getPresentAddressDist()));
        employee.setPermanentAddress1(ObjectUtils.defaultIfNull(employeeDto.getPermanentAddress1()));
        employee.setPermanentAddressDistrict(ObjectUtils.defaultIfNull(employeeDto.getPermanentAddressDistrict()));
        employee.setIpdConsultationFee(ObjectUtils.defaultIfNull(employeeDto.getIpdConsultationFee()));
        employee.setDegree1(ObjectUtils.defaultIfNull(employeeDto.getDegree1()));
        employee.setDegree2(ObjectUtils.defaultIfNull(employeeDto.getDegree2()));
        employee.setDegree3(ObjectUtils.defaultIfNull(employeeDto.getDegree3()));
        employee.setDegree4(ObjectUtils.defaultIfNull(employeeDto.getDegree4()));
        employee.setEmailPersonal(ObjectUtils.defaultIfNull(employeeDto.getEmailPersonal()));
        employee.setEmailOfficial(ObjectUtils.defaultIfNull(employeeDto.getEmailOfficial()));
        employee.setPlaceOfBirth(ObjectUtils.defaultIfNull(employeeDto.getPlaceOfBirth()));
        employee.setCardNo(ObjectUtils.defaultIfNull(employeeDto.getCardNo()));
        employee.setStatus(ObjectUtils.requireNonNullElse(employeeDto.getStatus(), 1));
        employee.setProfileImageFileId(ObjectUtils.defaultIfNull(employeeDto.getProfileImageFileId()));
        employee.setSignatureFileId(ObjectUtils.defaultIfNull(employeeDto.getSignatureFileId()));
        return employee;
    }
    
    public EmployeeDto getPersonDto(Employee employee){
        EmployeeDto employeeDto = new ModelMapper().map(employee, EmployeeDto.class);
        employeeDto.setJoinDate(DateUtility.getDateStringByPattern(employee.getJoinDate(), "dd/MM/yyyy"));
        return employeeDto;
    }
    
    /*public String employeeProfileImageSave(MultipartFile file) {
        return resourceBucketService.fileUpload(file, ResourceCategoryConstant.EmployeeProfilePicture);
    }
    
    public String employeeSignatureSave(MultipartFile file) {
        return resourceBucketService.fileUpload(file, ResourceCategoryConstant.EmployeeSignature);
    }
    
    public byte[] employeeProfileImageGet(String employeeId) {
        Optional<Employee> personOptional = employeeRepository.findById(employeeId);
        if(!personOptional.isPresent()) {
            throw new NotFoundException(String.format("Employee not found"));
        }
        return resourceBucketService.getFile(personOptional.get().getProfileImageFileId(),
                                             ResourceCategoryConstant.EmployeeProfilePicture);
    }
    public byte[] employeeSignatureImageGet(String employeeId) {
        Optional<Employee> personOptional = employeeRepository.findById(employeeId);
        if(!personOptional.isPresent()) {
            throw new NotFoundException(String.format("Employee not found"));
        }
        return resourceBucketService.getFile(personOptional.get().getSignatureFileId(),
                                             ResourceCategoryConstant.EmployeeSignature);
    }*/
    
}
