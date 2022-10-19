package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.EnumDto;
import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.controller.request_dto.*;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.EmployeeRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import static co.egen.somch.registration.service.predicate.EmployeePredicateService.getEmployeeSearchPredicate;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EntityManager entityManager;
    private final EntityValidationService entityValidationService;
    private final LookupDetailService lookupDetailService;

    public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
        var employee = new Employee();
        if (isUsernameExists(employeeDto)) {
            throw new IllegalArgumentException(String.format("Username already exist!"));
        }
        if (isEmployeeNcIdExists(employeeDto)) {
            throw new IllegalArgumentException(String.format("Employee NC ID already exist!"));
        }
        BeanUtils.copyProperties(employeeDto, employee);
        employee.setEmployeeTypeEnumValue(employeeDto.getEmployeeTypeEnumKey().getValue());

        employee.setSpecialityList(lookupDetailService
            .getLookupDetailDtoListAsString(employeeDto.getSpecialityList()));
        employeeRepository.save(employee);
        BeanUtils.copyProperties(employee, employeeDto);
        return employeeDto;
    }

    public EmployeeDto updateEmployee(String id, EmployeeDto employeeDto) {

        Employee employee  = entityValidationService.validateEmployee(id);

        if (isUsernameExists(employeeDto) && !employee.getUsername().equals(employeeDto.getUsername())) {
            throw new IllegalArgumentException(String.format("Username already exist!"));
        }
        if (isEmployeeNcIdExists(employeeDto) && !employee.getEmployeeNcId().equals(employeeDto.getEmployeeNcId())) {
            throw new IllegalArgumentException(String.format("Employee NC ID already exist!"));
        }

        BeanUtils.copyProperties(employeeDto, employee);
        employee.setEmployeeTypeEnumValue(employeeDto.getEmployeeTypeEnumKey().getValue());
        if(CollectionUtils.isNotEmpty(employeeDto.getSpecialityList())) {
            employee.setSpecialityList(lookupDetailService
                .getLookupDetailDtoListAsString(employeeDto.getSpecialityList()));
        }
        employeeRepository.save(employee);

        BeanUtils.copyProperties(employee, employeeDto);
        return employeeDto;
    }

    public void disableEmployee(String id) {
        Employee employee = entityValidationService.validateEmployee(id);
        employee.setEnabled(false);
        employeeRepository.save(employee);
    }

    public EmployeeDto getEmployeeById(String id) {
        Employee employee = entityValidationService.validateEmployee(id);
        var employeeDto = new EmployeeDto();
        BeanUtils.copyProperties(employee, employeeDto);
        if(StringUtils.isNotEmpty(employee.getSpecialityList())) {
            employeeDto.setSpecialityList(lookupDetailService
                .getLookupDetailDtoListFromString(employee.getSpecialityList()));
        }
        return employeeDto;
    }

    public Page<EmployeeDto> getAllEmployeePage(EmployeeSearchDto employeeSearchDto) {
        Predicate predicate = getEmployeeSearchPredicate(employeeSearchDto);
        Pageable pageable = PageRequest.of(employeeSearchDto.getPage(), employeeSearchDto.getSize());
        final QEmployee qEmployee = QEmployee.employee;
        final JPAQuery<Employee> query = new JPAQuery<>(entityManager);
        query.from(qEmployee)
                .orderBy(qEmployee.createdDate.desc())
                .where(predicate)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());
        List<Employee> employeeList = query.fetch();

        List<EmployeeDto> employeeDtoList = employeeList.stream()
                .map(employee -> {
                    var employeeDto = new EmployeeDto();
                    BeanUtils.copyProperties(employee, employeeDto);
                    return employeeDto;
                }).collect(Collectors.toList());
        return new PageImpl<>(employeeDtoList, pageable, query.fetchCount());
    }

    public Page<EmployeeDto> getAllEmployeeList(EmployeeSearchDto searchDto) {
        Predicate predicate = getEmployeeSearchPredicate(searchDto);
        final QEmployee qEmployee = QEmployee.employee;
        final JPAQuery<Employee> query = new JPAQuery<>(entityManager);
        List<Employee> employeeList = query.from(qEmployee)
            .where(predicate)
            .orderBy(qEmployee.createdDate.desc())
            .fetch();
        List<EmployeeDto> employeeDtoList = employeeList.stream()
                .filter(o -> Objects.requireNonNullElse(o.getEnabled(), true))
                .map(employee -> {
                    var employeeDto = new EmployeeDto();
                    BeanUtils.copyProperties(employee, employeeDto);
                    return employeeDto;
                }).collect(Collectors.toList());
        return new PageImpl<>(employeeDtoList);
    }



    public List<EnumDto> getEmployeeTypeEnumList() {
        return EmployeeTypeEnum.getEnumListWithKeyAndValue().stream()
                .map(le -> new EnumDto()
                        .setEnumKey(le.getValue0())
                        .setEnumValue(le.getValue1())
                )
                .collect(Collectors.toList());
    }


    public void forgetPassword(ForgetPasswordResetRequest forgetPasswordResetRequest) {
        var employeeEmail = forgetPasswordResetRequest.getEmail();
        var employee = entityValidationService.validateEmployeeByEmail(employeeEmail);
        var passwordCode = getRandomString(employeeEmail);
        employee.setForgetPasswordCode(passwordCode);
        employee.setForgetPasswordCodeGeneratedTime(LocalDateTime.now());
        employeeRepository.save(employee);

        //todo: need to remove
        String url = String.format("http://localhost:4220/auth/reset-password?email=%s&code=%s", employeeEmail, passwordCode);
        System.out.println(url);

        //todo: send email
    }

    public void passwordReset(PasswordResetRequest passwordResetRequest) {

        var employeeEmail = passwordResetRequest.getEmail();

        if (!passwordResetRequest.getNewPassword().equals(passwordResetRequest.getNewPasswordConfirm())) {
            throw new IllegalArgumentException(String
                    .format("New password and Re-type password don't match for user [%s]", employeeEmail));
        }

        var employee = entityValidationService
                .validateEmployeeByEmail(employeeEmail);

        //todo: password reset in Keycloak

        log.info("Password reset for user {}", employeeEmail);
    }

    public boolean codeVerify(VerifyForgetPasswordRequest request) {
        var email = request.getEmail();
        var code = request.getCode();
        employeeRepository.findByEmailAndForgetPasswordCode(email, code)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Employee not found with email [%s] and code [%s]", email, code)));
        return Boolean.TRUE;
    }

    public String getRandomString(String email) {
        var passwordCode = RandomStringUtils.random(6, Boolean.FALSE, Boolean.TRUE);
        if (employeeRepository.findByEmailAndForgetPasswordCode(email, passwordCode)
                .isPresent()) {
            getRandomString(email);
        }
        return passwordCode;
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


    public boolean isUsernameExists(EmployeeDto employeeDto) {
      return employeeRepository.findByUsername(employeeDto.getUsername()).isPresent();
    }

    public boolean isEmployeeNcIdExists(EmployeeDto employeeDto) {
        return employeeRepository.findByEmployeeNcId(employeeDto.getEmployeeNcId()).isPresent();
    }

}
