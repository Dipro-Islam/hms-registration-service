package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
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
        var employee = new Employee();
        BeanUtils.copyProperties(employeeDto, employee);
        //employee.setEmployeeTypeEnumValue(employeeDto.getEmployeeTypeEnumKey().getValue());
        Employee employeeDb =  employeeRepository.save(employee);

        var employeeDtoReturn = new EmployeeDto();
        BeanUtils.copyProperties(employeeDb, employeeDtoReturn);
        return employeeDtoReturn;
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
            BeanUtils.copyProperties(employeeDto, employee);
            //employee.setEmployeeTypeEnumValue(employeeDto.getEmployeeTypeEnumKey().getValue());
            ref.updatedEmployee = employeeRepository.save(employee);
        });
        BeanUtils.copyProperties(ref.updatedEmployee,employeeDto);
        return employeeDto;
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

        var employeeDto = new EmployeeDto();
        BeanUtils.copyProperties(employee, employeeDto);
        return employeeDto;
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

        List<EmployeeDto> employeeDtoList = employeeList.stream()
            .map(employee -> {
                var employeeDto = new EmployeeDto();
                BeanUtils.copyProperties(employee, employeeDto);
                return employeeDto;
            }).collect(Collectors.toList());
        return new PageImpl<>(employeeDtoList, pageable, query.stream().count()) ;
    }

    public Page<EmployeeDto> getAllEmployeeList() {
        //todo use transform service
        List<EmployeeDto> employeeDtoList = employeeRepository.findAll().stream()
            .filter(o-> Objects.requireNonNullElse(o.getEnabled(), true))
            .map(employee -> {
                var employeeDto = new EmployeeDto();
                BeanUtils.copyProperties(employee, employeeDto);
                return employeeDto;
            }).collect(Collectors.toList());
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

    /*
    public Employee getEmployee(EmployeeDto employeeDto){
        Employee employee = new ModelMapper().map(employeeDto, Employee.class);
        employee.setSalutation(employeeDto.getSalutation());
        employee.setFullName(employeeDto.getFullName());
        employee.setFirstName(employeeDto.getFirstName());
        employee.setLastName(employeeDto.getLastName());
        employee.setFatherName(employeeDto.getFatherName());
        employee.setMotherName(employeeDto.getMotherName());
        employee.setSpouseName(employeeDto.getSpouseName());
        employee.setGenderName(employeeDto.getGenderName());
        employee.setGenderId(employeeDto.getGenderId());
        employee.setMaritalStatus(employeeDto.getMaritalStatus());
        employee.setMaritalStatusId(employeeDto.getMaritalStatusId());
        employee.setDob(employeeDto.getDob());
        employee.setJoinDate(employeeDto.getJoinDate());
        employee.setJobTitleId(employeeDto.getJobTitleId());
        employee.setJobTitle(employeeDto.getJobTitle());
        employee.setJobType(employeeDto.getJobType());
        employee.setEmployeeTypeEnumKey(employeeDto.getEmployeeTypeEnumKey());
        employee.setBloodGroup(employeeDto.getBloodGroup());
        employee.setBloodGroupId(employeeDto.getBloodGroupId());
        employee.setReligion(employeeDto.getReligion());
        employee.setReligionId(employeeDto.getReligionId());
        employee.setPhoneHome(employeeDto.getPhoneHome());
        employee.setContactNumber(employeeDto.getContactNumber());
        employee.setPhoneOffice(employeeDto.getPhoneOffice());
        employee.setNationality(employeeDto.getNationality());
        employee.setPresentAddress1(employeeDto.getPresentAddress1());
        employee.setPresentAddress2(employeeDto.getPresentAddress2());
        employee.setPresentAddress3(employeeDto.getPresentAddress3());
        employee.setPresentAddressPost(employeeDto.getPresentAddressPost());
        employee.setPresentAddressDistrict(employeeDto.getPresentAddressDistrict());
        employee.setPresentAddressCountry(employeeDto.getPresentAddressCountry());
        employee.setPresentCareOfAddress(employeeDto.getPresentCareOfAddress());
        employee.setPermanentAddress1(employeeDto.getPresentAddress1());
        employee.setPermanentAddress2(employeeDto.getPresentAddress2());
        employee.setPermanentAddress3(employeeDto.getPresentAddress3());
        employee.setPermanentAddressPost(employeeDto.getPresentAddressPost());
        employee.setPermanentAddressDistrict(employeeDto.getPermanentAddressDistrict());
        employee.setPermanentAddressCountry(employeeDto.getPresentAddressCountry());

        employee.setIpdConsultationFee(employeeDto.getIpdConsultationFee());
        employee.setDegree1(employeeDto.getDegree1());
        employee.setDegree2(employeeDto.getDegree2());
        employee.setDegree3(employeeDto.getDegree3());
        employee.setDegree4(employeeDto.getDegree4());
        employee.setEmailPersonal(employeeDto.getEmailPersonal());
        employee.setEmailOfficial(employeeDto.getEmailOfficial());
        employee.setPlaceOfBirth(employeeDto.getPlaceOfBirth());
        employee.setProfileImageFileId(employeeDto.getProfileImageFileId());
        employee.setSignatureFileId(employeeDto.getSignatureFileId());
        return employee;
    }*/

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
