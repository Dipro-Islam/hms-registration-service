package co.egen.somch.registration.service.common;

import co.egen.somch.common.dto.registration_service.EmployeeResourceWiseAccessDto;
import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.repository.*;
import co.egen.somch.registration.service.predicate.EmployeeResourceWiseAccessPredicateService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class EntityValidationService {

  private final RoomRepository roomRepository;
  private final PatientAccountRepository patientAccountRepository;
  private final DepartmentRepository departmentRepository;
  private final PatientRegInfoRepository patientRegInfoRepository;
  private final LookupDetailRepository lookupDetailRepository;
  private final EmployeeRepository employeeRepository;
  private final DepartmentRoomRepository departmentRoomRepository;
  private final EmployeeResourceWiseAccessRepository employeeResourceWiseAccessRepository;

  public Department validateDepartment(String id) {
    Objects.requireNonNull(id);
    return departmentRepository.findById(id)
      .orElseThrow(() -> new UserInformException(String
        .format("Department not found with id: [%s]", id)));
  }

  public Room validateRoom(String id) {
    Objects.requireNonNull(id);
    return roomRepository.findById(id)
      .orElseThrow(() -> new UserInformException(
        String.format("Room not found with id: [%s]", id)));
  }

  public Employee validateEmployee(String id) {
    Objects.requireNonNull(id);
    return employeeRepository.findById(id)
      .orElseThrow(() -> new UserInformException(
        String.format("Employee not found with id [%s]", id)));
  }

  public Employee validateEmployeeByEmail(String email) {
    Objects.requireNonNull(email);
    return employeeRepository.findByEmailOfficial(email)
      .orElseThrow(() -> new UserInformException(
        String.format("Employee not found with email [%s]", email)));
  }

  public Employee validateEmployeeByIdAndType(String id, String employeeType) {
    Objects.requireNonNull(id);
    return employeeRepository.findByIdAndEmployeeTypeEnumKey(id, EmployeeTypeEnum.valueOf(employeeType))
      .orElseThrow(() -> new UserInformException(
        String.format("Employee not found with id [%s] and type [%s]", id, employeeType)));
  }

  public DepartmentRoom validateDepartmentRoom(String id) {
    Objects.requireNonNull(id);
    return departmentRoomRepository.findById(id)
      .orElseThrow(() -> new UserInformException(
        String.format("Department Room not found with id [%s]", id)));
  }

  public PatientAccount validatePatient(String id) {
    Objects.requireNonNull(id);
    return patientAccountRepository.findById(id)
      .orElseThrow(() -> new UserInformException(String
        .format("Room not found with id: [%s]", id)));
  }

  public PatientRegInfo validatePatientRegInfo(String id) {
    Objects.requireNonNull(id);
    return patientRegInfoRepository.findById(id)
      .orElseThrow(() -> new UserInformException(String
        .format("PatientAccount Registration not found with id: [%s]", id)));
  }

  public LookupDetail validateLookupDetail(String id) {
    Objects.requireNonNull(id);
    return lookupDetailRepository.findById(id)
      .orElseThrow(() -> new UserInformException(String
        .format("Lookup not found with id: [%s]", id)));
  }

  public Boolean validateDuplicateResourceWiseAccess(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    Predicate predicate = EmployeeResourceWiseAccessPredicateService.searchDuplicate(employeeResourceWiseAccessDto);
    return employeeResourceWiseAccessRepository.exists(predicate);
  }

  public Boolean validateDuplicateResourceWiseAccessForSave(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {

    BooleanBuilder bb = new BooleanBuilder();
    QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessDto.getEmployeeId())) {
      bb.and(qEmployeeResourceWiseAccess.employeeId.eq(employeeResourceWiseAccessDto.getEmployeeId()));
    }
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessDto.getResourceId())) {
      bb.and(qEmployeeResourceWiseAccess.resourceId.eq(employeeResourceWiseAccessDto.getResourceId()));
    }
    if (CollectionUtils.isNotEmpty(employeeResourceWiseAccessDto.getResourceWiseAccessEnumDtoList())) {
      bb.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(employeeResourceWiseAccessDto.getResourceWiseAccessEnumDtoList()
        .stream().map(e -> e.getResourceWiseAccessEnumKey()).collect(Collectors.toList())));
    }
    return employeeResourceWiseAccessRepository.exists(bb);
  }

  public Boolean validateDuplicateResourceWiseAccessForUpdate(EmployeeResourceWiseAccessDto employeeResourceWiseAccessDto) {
    BooleanBuilder bb = new BooleanBuilder();
    QEmployeeResourceWiseAccess qEmployeeResourceWiseAccess = QEmployeeResourceWiseAccess.employeeResourceWiseAccess;
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessDto.getEmployeeId())) {
      bb.and(qEmployeeResourceWiseAccess.employeeId.eq(employeeResourceWiseAccessDto.getEmployeeId()));
    }
    if (StringUtils.isNotEmpty(employeeResourceWiseAccessDto.getResourceId())) {
      bb.and(qEmployeeResourceWiseAccess.resourceId.eq(employeeResourceWiseAccessDto.getResourceId()));
    }
    if (CollectionUtils.isNotEmpty(employeeResourceWiseAccessDto.getResourceWiseAccessEnumDtoList())) {
      bb.and(qEmployeeResourceWiseAccess.resourceWiseAccessEnumKey.in(employeeResourceWiseAccessDto.getResourceWiseAccessEnumDtoList()
        .stream().map(e -> e.getResourceWiseAccessEnumKey()).collect(Collectors.toList())));
    }
    return employeeResourceWiseAccessRepository.exists(bb);
  }

  public EmployeeResourceWiseAccess validateEmployeeResourceWiseAccess(String id) {
    Objects.requireNonNull(id);
    return employeeResourceWiseAccessRepository.findById(id)
      .orElseThrow(() -> new UserInformException(String
        .format("EmployeeResourceWiseAccess not found with id: [%s]", id)));
  }
}
