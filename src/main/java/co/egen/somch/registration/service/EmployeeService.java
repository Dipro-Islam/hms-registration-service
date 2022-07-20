package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.EnumDto;
import co.egen.somch.common.enums.registration_service.EmployeeTypeEnum;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.controller.request_dto.EmployeeSearchDto;
import co.egen.somch.registration.controller.request_dto.ForgetPasswordResetRequest;
import co.egen.somch.registration.controller.request_dto.PasswordResetRequest;
import co.egen.somch.registration.controller.request_dto.VerifyForgetPasswordRequest;
import co.egen.somch.registration.controller.response_dto.DepartmentWithRoomListResponse;
import co.egen.somch.registration.controller.response_dto.RoomResponse;
import co.egen.somch.registration.entity.*;
import co.egen.somch.registration.entity.QDepartment;
import co.egen.somch.registration.entity.QDepartmentRoom;
import co.egen.somch.registration.entity.QEmployee;
import co.egen.somch.registration.entity.QEmployeeRoom;
import co.egen.somch.registration.entity.QRoom;
import co.egen.somch.registration.repository.EmployeeDepartmentRepository;
import co.egen.somch.registration.repository.EmployeeRepository;
import co.egen.somch.registration.repository.EmployeeRoomRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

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
    private final EmployeeRoomRepository employeeRoomRepository;
    private final EntityManager entityManager;
    private final EntityValidationService entityValidationService;
    private final EmployeeDepartmentRepository employeeDepartmentRepository;


    public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
        var employee = new Employee();

        //todo camelcase convention missing
        Optional<Employee> duplicateCheck = employeeRepository.findByUsername(employeeDto.getUsername());
        if (duplicateCheck.isPresent()) {
            throw new NotFoundException(String.format("User name already exist!"));
        }
        BeanUtils.copyProperties(employeeDto, employee);
        employee.setEmployeeTypeEnumValue(employeeDto.getEmployeeTypeEnumKey().getValue());

        Employee employeeDb = employeeRepository.save(employee);

        // todo: need to set the employee id to keyclock security
        var employeeDtoReturn = new EmployeeDto();
        BeanUtils.copyProperties(employeeDb, employeeDtoReturn);
        return employeeDtoReturn;
    }

    public EmployeeDto updateEmployee(String id, EmployeeDto employeeDto) {
        Optional<Employee> employeeOptional = employeeRepository.findById(id);
        if (employeeOptional.isEmpty()) {
            throw new NotFoundException(String.format("Employee not found with id [%s]", id));
        }
        var ref = new Object() {
            Employee updatedEmployee;
        };
        employeeOptional.ifPresent(employee -> {
            BeanUtils.copyProperties(employeeDto, employee);
            employee.setEmployeeTypeEnumValue(employeeDto.getEmployeeTypeEnumKey().getValue());
            ref.updatedEmployee = employeeRepository.save(employee);
        });
        BeanUtils.copyProperties(ref.updatedEmployee, employeeDto);
        return employeeDto;
    }

    public void disableEmployee(String id) {
        Optional<Employee> employeeOptional = employeeRepository.findById(id);
        if (employeeOptional.isEmpty()) {
            throw new NotFoundException(String.format("Employee not found with id [%s]", id));
        }
        employeeOptional.ifPresent(employee -> {
            employee.setEnabled(false);
            employeeRepository.save(employee);
        });
    }

    public EmployeeDto getEmployeeById(String id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(
                () -> new NotFoundException(String.format("Employee not found with id [%s]", id)));

        var employeeDto = new EmployeeDto();
        BeanUtils.copyProperties(employee, employeeDto);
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

        var employee = entityValidationService
                .validateEmployeeByEmail(employeeEmail);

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

    public List<DepartmentWithRoomListResponse> getEmployeeDepartmentRoomList(String employeeId) {

        final QRoom room = QRoom.room;
        final QEmployeeRoom employeeRoom = QEmployeeRoom.employeeRoom;
        final QDepartment department = QDepartment.department;
        final QDepartmentRoom departmentRoom = QDepartmentRoom.departmentRoom;
        
        final JPAQuery<EmployeeRoom> employeeRoomQuery = new JPAQuery<>(entityManager);
        final JPAQuery<DepartmentRoom> departmentRoomQuery = new JPAQuery<>(entityManager);

        /*var roomListByEmployee = employeeRoomQuery.from(employeeRoom)
                .leftJoin(employeeRoom.room, room).fetchJoin()
                .where(employeeRoom.employeeId.eq(employeeId)
                        .and(employeeRoom.enabled.eq(Boolean.TRUE)))
                .fetch();*/

        //todo from ResourceWiseAccessEnum
        List<EmployeeRoom> employeeRoomList = employeeRoomQuery.from(employeeRoom)
                .where(employeeRoom.employeeId.eq(employeeId).and(employeeRoom.enabled.eq(Boolean.TRUE)))
                .fetch();
        
        if(CollectionUtils.isEmpty(employeeRoomList)) {
            throw new RuntimeException("No rom is assigned for this doctor");
        }
        
        List<String> employeeRoomIdList = employeeRoomList.stream()
                .map(itm -> itm.getRoomId())
                //.peek(System.out::println)
                .collect(Collectors.toList());

        var departmentRoomList = departmentRoomQuery.from(departmentRoom)
                .leftJoin(departmentRoom.department, department).fetchJoin()
                .leftJoin(departmentRoom.room, room).fetchJoin()
                .where(departmentRoom.roomId.in(employeeRoomIdList)
                        .and(departmentRoom.enabled.eq(Boolean.TRUE)))
                .fetch();

        var departmentMap = departmentRoomList.stream()
                .collect(Collectors
                        .toMap(itm -> itm.getDepartmentId(), itm -> itm.getDepartment(), (itm1, itm2) -> itm1));

        var departmentRoomGroupMap = departmentRoomList.stream()
                .collect(Collectors.groupingBy(DepartmentRoom::getDepartmentId));

        return departmentRoomGroupMap.entrySet()
                .stream()
                .map(itm -> DepartmentWithRoomListResponse.builder()
                        .departmentId(itm.getKey())
                        .departmentName(departmentMap.get(itm.getKey()).getName())
                        .roomResponseList(itm.getValue().stream()
                                .map(r -> RoomResponse.builder()
                                        .roomId(r.getRoom().getId())
                                        .roomName(r.getRoom().getName())
                                        .description(r.getRoom().getDescription())
                                        .capacity(r.getRoom().getCapacity())
                                        .build())
                                .collect(Collectors.toList()))
                        .build())
                .collect(Collectors.toList());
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
