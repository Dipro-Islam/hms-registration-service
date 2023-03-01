package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.EmployeeWithPasswordDto;
import co.egen.somch.common.dto.registration_service.EnumDto;
import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.registration.controller.request_dto.EmployeeSearchDto;
import co.egen.somch.registration.controller.request_dto.ForgetPasswordResetRequest;
import co.egen.somch.registration.controller.request_dto.PasswordResetRequest;
import co.egen.somch.registration.controller.request_dto.VerifyForgetPasswordRequest;
import co.egen.somch.registration.entity.Employee;
import co.egen.somch.registration.entity.QEmployee;
import co.egen.somch.registration.repository.EmployeeDepartmentRepository;
import co.egen.somch.registration.repository.EmployeeRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.transform.DepartmentTransformService;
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
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static co.egen.somch.registration.service.predicate.EmployeePredicateService.getEmployeeSearchPredicate;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeService {

  private final EmployeeRepository employeeRepository;
  private final EntityManager entityManager;
  private final EntityValidationService entityValidationService;
  private final LookupDetailService lookupDetailService;
  private final PasswordEncoder passwordEncoder;
  private final EmployeeDepartmentService employeeDepartmentService;
  private final EmployeeDepartmentRepository employeeDepartmentRepository;

  @Transactional
  public EmployeeDto saveEmployee(EmployeeWithPasswordDto employeeWithPasswordDto) {
    var employee = new Employee();

    if (isUsernameExists(employeeWithPasswordDto)) {
      throw new IllegalArgumentException(String.format("Username already exist!"));
    }
    if (isEmployeeNcIdExists(employeeWithPasswordDto)) {
      throw new IllegalArgumentException(String.format("Employee NC ID already exist!"));
    }
    // password has to be minimum 1 character upper , minimum 1 character lower and minimum 6 digit
    if (!isValidPassword(employeeWithPasswordDto.getPassword())) {
      throw new IllegalArgumentException("Password policy violation error !!!");
    }
    BeanUtils.copyProperties(employeeWithPasswordDto, employee);
    employee.setPassword(employeeWithPasswordDto.getPassword());
    employee.setEmployeeTypeEnumValue(employeeWithPasswordDto.getEmployeeTypeEnumKey().getValue());

    if (Objects.nonNull(employeeWithPasswordDto.getSpecialityList())) {
      employee.setSpecialityList(lookupDetailService
        .getLookupDetailDtoListAsString(employeeWithPasswordDto.getSpecialityList()));
    }
    employee.setPassword(passwordEncoder.encode(employee.getPassword()));
    employeeRepository.save(employee);
    BeanUtils.copyProperties(employee, employeeWithPasswordDto);
    if(CollectionUtils.isNotEmpty(employeeWithPasswordDto.getDepartmentIdList())) {
      employeeDepartmentService.saveAll(employee, employeeWithPasswordDto.getDepartmentIdList());
    }
    return employeeWithPasswordDto;
  }

  @Transactional
  public EmployeeDto updateEmployee(String id, EmployeeWithPasswordDto employeeWithPasswordDto) {

    Employee employee = entityValidationService.validateEmployee(id);

    if (isUsernameExists(employeeWithPasswordDto) && !employee.getUsername().equals(employeeWithPasswordDto.getUsername())) {
      throw new IllegalArgumentException(String.format("Username already exist!"));
    }
    if (isEmployeeNcIdExists(employeeWithPasswordDto) && !employee.getEmployeeNcId().equals(employeeWithPasswordDto.getEmployeeNcId())) {
      throw new IllegalArgumentException(String.format("Employee NC ID already exist!"));
    }

    if (StringUtils.isNotEmpty(employeeWithPasswordDto.getPassword())
      && StringUtils.isNotEmpty(employeeWithPasswordDto.getConfirmPassword())) {
      // password has to be minimum 1 character upper , minimum 1 character lower and minimum 6 digit
      if (!isValidPassword(employeeWithPasswordDto.getPassword())) {
        throw new IllegalArgumentException("Password policy violation error !!!");
      }
      employeeWithPasswordDto.setPassword(passwordEncoder.encode(employeeWithPasswordDto.getPassword()));
    } else {
      employeeWithPasswordDto.setPassword(employee.getPassword());
    }

    BeanUtils.copyProperties(employeeWithPasswordDto, employee);

    employee.setEmployeeTypeEnumValue(employeeWithPasswordDto.getEmployeeTypeEnumKey().getValue());
    if (CollectionUtils.isNotEmpty(employeeWithPasswordDto.getSpecialityList())) {
      employee.setSpecialityList(lookupDetailService
        .getLookupDetailDtoListAsString(employeeWithPasswordDto.getSpecialityList()));
    }
    employeeRepository.save(employee);
    BeanUtils.copyProperties(employee, employeeWithPasswordDto);
    if(CollectionUtils.isNotEmpty(employeeWithPasswordDto.getDepartmentIdList())) {
      employeeDepartmentRepository.deleteAll(employeeDepartmentRepository.findAllByEmployeeId(employee.getId()));
      employeeDepartmentService.saveAll(employee, employeeWithPasswordDto.getDepartmentIdList());
    }
    return employeeWithPasswordDto;
  }

  public EmployeeDto updateEmployeeProfile(String id, EmployeeWithPasswordDto employeeWithPasswordDto) {

    Employee employee = entityValidationService.validateEmployee(id);

    if (isUsernameExists(employeeWithPasswordDto) && !employee.getUsername().equals(employeeWithPasswordDto.getUsername())) {
      throw new IllegalArgumentException(String.format("Username already exist!"));
    }
    if (isEmployeeNcIdExists(employeeWithPasswordDto) && !employee.getEmployeeNcId().equals(employeeWithPasswordDto.getEmployeeNcId())) {
      throw new IllegalArgumentException(String.format("Employee NC ID already exist!"));
    }

    if (StringUtils.isNotEmpty(employeeWithPasswordDto.getPassword())
      && StringUtils.isNotEmpty(employeeWithPasswordDto.getConfirmPassword())) {
      // password has to be minimum 1 character upper , minimum 1 character lower and minimum 6 digit
      if (!isValidPassword(employeeWithPasswordDto.getPassword())) {
        throw new IllegalArgumentException("Password policy violation error !!!");
      }
      employeeWithPasswordDto.setPassword(passwordEncoder.encode(employeeWithPasswordDto.getPassword()));
    } else {
      employeeWithPasswordDto.setPassword(employee.getPassword());
    }

    BeanUtils.copyProperties(employeeWithPasswordDto, employee);

    employee.setEmployeeTypeEnumValue(employeeWithPasswordDto.getEmployeeTypeEnumKey().getValue());
    if (CollectionUtils.isNotEmpty(employeeWithPasswordDto.getSpecialityList())) {
      employee.setSpecialityList(lookupDetailService
        .getLookupDetailDtoListAsString(employeeWithPasswordDto.getSpecialityList()));
    }
    employeeRepository.save(employee);

    BeanUtils.copyProperties(employee, employeeWithPasswordDto);
    return employeeWithPasswordDto;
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
    if (StringUtils.isNotEmpty(employee.getSpecialityList())) {
      employeeDto.setSpecialityList(lookupDetailService
        .getLookupDetailDtoListFromString(employee.getSpecialityList()));
    }
    employeeDto.setDepartmentIdList(DepartmentTransformService.toDepartmentIdList(employeeDepartmentRepository.findAllByEmployeeId(employee.getId())));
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

    String url = String.format("http://localhost:4220/auth/reset-password?email=%s&code=%s", employeeEmail, passwordCode);
    System.out.println(url);

  }

  public void passwordReset(PasswordResetRequest passwordResetRequest) {

    var employeeEmail = passwordResetRequest.getEmail();

    if (!passwordResetRequest.getNewPassword().equals(passwordResetRequest.getNewPasswordConfirm())) {
      throw new IllegalArgumentException(String
        .format("New password and Re-type password don't match for user [%s]", employeeEmail));
    }

    log.info("Password reset for user {}", employeeEmail);
  }

  public boolean codeVerify(VerifyForgetPasswordRequest request) {
    var email = request.getEmail();
    var code = request.getCode();
    employeeRepository.findByEmailOfficialAndForgetPasswordCode(email, code)
      .orElseThrow(() -> new UserInformException(String
        .format("Employee not found with email [%s] and code [%s]", email, code)));
    return Boolean.TRUE;
  }

  public String getRandomString(String email) {
    var passwordCode = RandomStringUtils.random(6, Boolean.FALSE, Boolean.TRUE);
    if (employeeRepository.findByEmailOfficialAndForgetPasswordCode(email, passwordCode)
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
            throw new UserInformException(String.format("Employee not found"));
        }
        return resourceBucketService.getFile(employeeOptional.get().getProfileImageFileId(),
                                             ResourceCategoryConstant.EmployeeProfilePicture);
    }
    public byte[] employeeSignatureImageGet(String employeeId) {
        Optional<Employee> employeeOptional = employeeRepository.findById(employeeId);
        if(!employeeOptional.isPresent()) {
            throw new UserInformException(String.format("Employee not found"));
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

  public static boolean isValidPassword(String password) {
    return password.length() >= 6 && isUpperCharacterExists(password)
      && isLowerCharacterExists(password)
      && !isSpaceCharacterExists(password);
  }

  public static boolean isUpperCharacterExists(String password) {
    return IntStream.range(0, password.length())
      .filter(itm -> Character.isUpperCase(password.charAt(itm)))
      .findFirst().isPresent();
  }

  public static boolean isLowerCharacterExists(String password) {
    return IntStream.rangeClosed(0, password.length())
      .filter(itm -> !Character.isUpperCase(password.charAt(itm)))
      .findFirst().isPresent();
  }

  public static boolean isSpaceCharacterExists(String password) {
    return IntStream.range(0, password.length())
      .filter(itm -> Character.isSpaceChar(password.charAt(itm)))
      .findFirst().isPresent();
  }

}
