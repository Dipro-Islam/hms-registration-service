package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.controller.request_dto.EmployeeSearchDto;
import co.egen.somch.registration.dto.EmployeeDto;
import co.egen.somch.registration.dto.EnumDto;
import co.egen.somch.registration.entity.Employee;
import co.egen.somch.registration.entity.EmployeeRoom;
import co.egen.somch.registration.entity.QEmployee;
import co.egen.somch.registration.entity.QEmployeeRoom;
import co.egen.somch.registration.enums.EmployeeTypeEnum;
import co.egen.somch.registration.repository.EmployeeRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.predicate.EmployeePredicateService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
        Predicate predicate = EmployeePredicateService.getEmployeeSearchPredicate(employeeSearchDto);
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

    public Page<EmployeeDto> getAllEmployeeList() {
        List<EmployeeDto> employeeDtoList = employeeRepository.findAll().stream()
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
