package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.utill.ObjectUtils;
import co.egen.somch.registration.controller.request_dto.EmployeeSearchDto;
import co.egen.somch.registration.dto.EmployeeDto;
import co.egen.somch.registration.entity.Employee;
import co.egen.somch.registration.entity.EmployeeRoom;
import co.egen.somch.registration.entity.QEmployee;
import co.egen.somch.registration.entity.QEmployeeRoom;
import co.egen.somch.registration.enums.EmployeeTypeEnum;
import co.egen.somch.registration.repository.EmployeeRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EntityManager entityManager;
    private final EntityValidationService entityValidationService;


    public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
        /*if(Objects.isNull(employeeDto.getProfileImageFileId())){
            throw new RuntimeException("upload a profile image first");
        }*/
        Employee employee = new ModelMapper().map(employeeDto, Employee.class);
        employee.setEmployeeTypeEnumValue(employeeDto.getEmployeeTypeEnumKey().getValue());
        Employee employeeDb =  employeeRepository.save(employee);
        //todo use transform service
        return new ModelMapper().map(employeeDb, EmployeeDto.class);
    }

    public EmployeeDto updateEmployee(String id, EmployeeDto employeeDto) {
        Optional<Employee> employeeOptional = employeeRepository.findById(id);
        if(employeeOptional.isEmpty()) {
            throw new NotFoundException(String.format("Employee not found with id [%s]", id));
        }
        var ref = new Object() {
            Employee updatedEmployee;
        };
        employeeOptional.ifPresent(employee -> {
            employee = getEmployee(employeeDto);
            ref.updatedEmployee = employeeRepository.save(employee);
        });
        //todo use transform service
        return new ModelMapper().map(ref.updatedEmployee, EmployeeDto.class);
    }

    public void disableEmployee(String id) {
        Optional<Employee> employeeOptional = employeeRepository.findById(id);
        if(employeeOptional.isEmpty()) {
            throw new NotFoundException(String.format("Employee not found with id [%s]", id));
        }
        employeeOptional.ifPresent(employee -> {
            employee.setEnabled(false);
            employeeRepository.save(employee);
        });
    }

    public EmployeeDto getEmployeeById(String id){
        Employee employee = employeeRepository.findById(id).orElseThrow(
            ()->new NotFoundException(String.format("Employee not found with id [%s]", id)));
        //todo use transform service
        return new ModelMapper().map(employee, EmployeeDto.class);
    }

    public Page<EmployeeDto> getAllEmployeePage(EmployeeSearchDto employeeSearchDto) {
        final QEmployee qEmployee = QEmployee.employee;
        BooleanBuilder whereCondition = new BooleanBuilder();
        if (!StringUtils.isEmpty(employeeSearchDto.getSearchTerm())) {
            whereCondition.or(qEmployee.id.eq(employeeSearchDto.getSearchTerm()));
            whereCondition.or(qEmployee.fullName.eq(employeeSearchDto.getSearchTerm()));
            whereCondition.or(qEmployee.firstName.eq(employeeSearchDto.getSearchTerm()));
            whereCondition.or(qEmployee.lastName.eq(employeeSearchDto.getSearchTerm()));
        }
        Pageable pageable = PageRequest.of(employeeSearchDto.getPage(), employeeSearchDto.getSize());
        final JPAQuery<Employee> query = new JPAQuery<>(entityManager);
        query.from(qEmployee)
            .orderBy(qEmployee.id.desc())
            .where(whereCondition.and(qEmployee.enabled.eq(true)))
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset());
        List<Employee> employeeList = query.fetch();
        //todo use transform service
        List<EmployeeDto> employeeDtoList = employeeList.stream()
            .map(employee -> new ModelMapper().map(employee, EmployeeDto.class))
            .collect(Collectors.toList());
        return new PageImpl<>(employeeDtoList, pageable, query.fetchCount()) ;
    }

    public Page<EmployeeDto> getAllEmployeeList() {
        //todo use transform service
        List<EmployeeDto> employeeDtoList = employeeRepository.findAll().stream()
            .filter(o-> Objects.requireNonNullElse(o.getEnabled(), true))
            .map(employee -> new ModelMapper().map(employee, EmployeeDto.class))
            .collect(Collectors.toList());
        return new PageImpl<>(employeeDtoList);
    }

    public List<EmployeeDto> getAllEmployeeByRoomId(String employeeType, String roomId) {
        entityValidationService.validateRoom(roomId);
        final QEmployeeRoom er = QEmployeeRoom.employeeRoom;
        final QEmployee emp = QEmployee.employee;
        final JPAQuery<EmployeeRoom> query = new JPAQuery<>(entityManager);

        return query.from(er)
            .leftJoin(er.employee, emp)
            .where(
                er.enabled.eq(true)
                    .and(er.roomId.eq(roomId))
                    .and(er.employee.employeeTypeEnumKey.eq(EmployeeTypeEnum.valueOf(employeeType)))
            )
            .fetch()
            .stream()
            .map(employeeRoom -> {
                var employeeDto = new EmployeeDto();
                BeanUtils.copyProperties(employeeRoom.getEmployee(), employeeDto);
                return employeeDto;
            }).collect(Collectors.toList());
    }

    public Employee getEmployee(EmployeeDto employeeDto){
        Employee employee = new ModelMapper().map(employeeDto, Employee.class);
        employee.setEmail(ObjectUtils.defaultIfNull(employeeDto.getEmail()));
        employee.setDesignation(ObjectUtils.defaultIfNull(employeeDto.getDesignation()));
        employee.setSalutation(ObjectUtils.defaultIfNull(employeeDto.getSalutation()));
        employee.setFullName(ObjectUtils.defaultIfNull(employeeDto.getFullName()));
        employee.setFirstName(ObjectUtils.defaultIfNull(employeeDto.getFirstName()));
        employee.setLastName(ObjectUtils.defaultIfNull(employeeDto.getLastName()));
        employee.setFatherName(ObjectUtils.defaultIfNull(employeeDto.getFatherName()));
        employee.setMotherName(ObjectUtils.defaultIfNull(employeeDto.getMotherName()));
        employee.setSpouseName(ObjectUtils.defaultIfNull(employeeDto.getSpouseName()));
        employee.setGenderName(ObjectUtils.defaultIfNull(employeeDto.getGenderName()));
        employee.setGenderId(ObjectUtils.defaultIfNull(employeeDto.getGenderId()));
        employee.setMaritalTxt(ObjectUtils.defaultIfNull(employeeDto.getMaritalTxt()));
        employee.setMaritalId(ObjectUtils.defaultIfNull(employeeDto.getMaritalId()));
        employee.setDob(employeeDto.getDob());
        employee.setJoinDate(employeeDto.getJoinDate());
        employee.setJobTitleId(ObjectUtils.defaultIfNull(employeeDto.getJobTitleId()));
        employee.setJobTitle(ObjectUtils.defaultIfNull(employeeDto.getJobTitle()));
        employee.setJobType(ObjectUtils.defaultIfNull(employeeDto.getJobType()));
        employee.setEmployeeTypeEnumKey(ObjectUtils.defaultIfNull(employeeDto.getEmployeeTypeEnumKey()));
        employee.setBloodGroup(ObjectUtils.defaultIfNull(employeeDto.getBloodGroup()));
        employee.setBloodGroupId(ObjectUtils.defaultIfNull(employeeDto.getBloodGroupId()));
        employee.setReligion(ObjectUtils.defaultIfNull(employeeDto.getReligion()));
        employee.setReligionId(ObjectUtils.defaultIfNull(employeeDto.getReligionId()));
        employee.setPhoneHome(ObjectUtils.defaultIfNull(employeeDto.getPhoneHome()));
        employee.setPhoneMobile(ObjectUtils.defaultIfNull(employeeDto.getPhoneMobile()));
        employee.setPhoneOffice(ObjectUtils.defaultIfNull(employeeDto.getPhoneOffice()));
        employee.setNationality(ObjectUtils.defaultIfNull(employeeDto.getNationality()));
        employee.setPresentAddress1(ObjectUtils.defaultIfNull(employeeDto.getPresentAddress1()));
        employee.setPresentAddress2(ObjectUtils.defaultIfNull(employeeDto.getPresentAddress2()));
        employee.setPresentAddress3(ObjectUtils.defaultIfNull(employeeDto.getPresentAddress3()));
        employee.setPresentAddressPost(ObjectUtils.defaultIfNull(employeeDto.getPresentAddressPost()));
        employee.setPresentAddressDist(ObjectUtils.defaultIfNull(employeeDto.getPresentAddressDist()));
        employee.setPresentAddressCountry(ObjectUtils.defaultIfNull(employeeDto.getPresentAddressCountry()));
        employee.setPresentCareOfAddress(ObjectUtils.defaultIfNull(employeeDto.getPresentCareOfAddress()));
        employee.setPermanentAddress1(ObjectUtils.defaultIfNull(employeeDto.getPresentAddress1()));
        employee.setPermanentAddress2(ObjectUtils.defaultIfNull(employeeDto.getPresentAddress2()));
        employee.setPermanentAddress3(ObjectUtils.defaultIfNull(employeeDto.getPresentAddress3()));
        employee.setPermanentAddressPost(ObjectUtils.defaultIfNull(employeeDto.getPresentAddressPost()));
        employee.setPermanentAddressDistrict(ObjectUtils.defaultIfNull(employeeDto.getPermanentAddressDistrict()));
        employee.setPermanentAddressCountry(ObjectUtils.defaultIfNull(employeeDto.getPresentAddressCountry()));

        employee.setIpdConsultationFee(ObjectUtils.defaultIfNull(employeeDto.getIpdConsultationFee()));
        employee.setDegree1(ObjectUtils.defaultIfNull(employeeDto.getDegree1()));
        employee.setDegree2(ObjectUtils.defaultIfNull(employeeDto.getDegree2()));
        employee.setDegree3(ObjectUtils.defaultIfNull(employeeDto.getDegree3()));
        employee.setDegree4(ObjectUtils.defaultIfNull(employeeDto.getDegree4()));
        employee.setEmailPersonal(ObjectUtils.defaultIfNull(employeeDto.getEmailPersonal()));
        employee.setEmailOfficial(ObjectUtils.defaultIfNull(employeeDto.getEmailOfficial()));
        employee.setPlaceOfBirth(ObjectUtils.defaultIfNull(employeeDto.getPlaceOfBirth()));
        employee.setProfileImageFileId(ObjectUtils.defaultIfNull(employeeDto.getProfileImageFileId()));
        employee.setSignatureFileId(ObjectUtils.defaultIfNull(employeeDto.getSignatureFileId()));
        return employee;
    }


/*    public EmployeeDto getEmployeeDto(Employee employee){
        EmployeeDto employeeDto = new ModelMapper().map(employee, EmployeeDto.class);
        //employeeDto.setJoinDate(DateUtility.getDateStringByPattern(employee.getJoinDate(), "dd/MM/yyyy"));
        return employeeDto;
    }*/

    /*public String employeeProfileImageSave(MultipartFile file) {
        return resourceBucketService.fileUpload(file, ResourceCategoryConstant.EmployeeProfilePicture);
    }
    
    public String employeeSignatureSave(MultipartFile file) {
        return resourceBucketService.fileUpload(file, ResourceCategoryConstant.EmployeeSignature);
    }
    
    public byte[] employeeProfileImageGet(String employeeId) {
        Optional<Employee> employeeOptional = employeeRepository.findById(employeeId);
        if(!employeeOptional.isPresent()) {
            throw new NotFoundException(String.format("Employee not found"));
        }
        return resourceBucketService.getFile(employeeOptional.get().getProfileImageFileId(),
                                             ResourceCategoryConstant.EmployeeProfilePicture);
    }
    public byte[] employeeSignatureImageGet(String employeeId) {
        Optional<Employee> employeeOptional = employeeRepository.findById(employeeId);
        if(!employeeOptional.isPresent()) {
            throw new NotFoundException(String.format("Employee not found"));
        }
        return resourceBucketService.getFile(employeeOptional.get().getSignatureFileId(),
                                             ResourceCategoryConstant.EmployeeSignature);
    }*/

}
