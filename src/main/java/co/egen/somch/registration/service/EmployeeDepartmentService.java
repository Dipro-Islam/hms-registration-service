package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.dto.EmployeeDepartmentDto;
import co.egen.somch.registration.entity.EmployeeDepartment;
import co.egen.somch.registration.proxy.authorization_service.AuthorizationServiceProxyImpl;
import co.egen.somch.registration.repository.DepartmentRepository;
import co.egen.somch.registration.repository.EmployeeDepartmentRepository;
import co.egen.somch.registration.repository.PatientAccountRepository;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class EmployeeDepartmentService {
    
    private final EntityManager entityManager;
    private final PatientAccountRepository patientAccountRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeDepartmentRepository employeeDepartmentRepository;
    private final AuthorizationServiceProxyImpl authorizationServiceProxyImpl;
    
    @Autowired
    public EmployeeDepartmentService(EntityManager entityManager,
                                     PatientAccountRepository patientAccountRepository,
                                     DepartmentRepository departmentRepository,
                                     EmployeeDepartmentRepository employeeDepartmentRepository,
                                     AuthorizationServiceProxyImpl authorizationServiceProxyImpl) {
        this.entityManager = entityManager;
        this.patientAccountRepository = patientAccountRepository;
        this.departmentRepository = departmentRepository;
        this.employeeDepartmentRepository = employeeDepartmentRepository;
        this.authorizationServiceProxyImpl = authorizationServiceProxyImpl;
    }
    
    public EmployeeDepartment saveEmployeeDepartment(EmployeeDepartmentDto employeeDepartmentDto) {
        //this.adminServiceProxyImpl.updateEmployeeDepartmentAttribute(employeeDepartmentDto.getPatientAccount());
       /* EmployeeDepartment employeeDepartment = new ModelMapper().map(grantServiceUnitDto, EmployeeDepartment.class);
        PatientAccount user = null;
        Department department = null;
        if (Objects.nonNull(grantServiceUnitDto.getUserId())) {
            Long userId = grantServiceUnitDto.getUserId();
            user = userRepository.findById(userId).orElseThrow(()->new NotFoundException(String
                    .format("PatientAccount not found with id [%s]", userId)));
            employeeDepartment.setPatientAccount(user);
            employeeDepartment.setUsername(user.getUsername());
        }
        if (Objects.nonNull(grantServiceUnitDto.getDepartmentId())) {
            Long serviceUnitId = grantServiceUnitDto.getDepartmentId();
            Optional<Department> serviceUnitOptional = departmentRepository.findById(serviceUnitId);
            if (!serviceUnitOptional.isPresent()) {
                throw new NotFoundException(String
                        .format("Service unit not found with id [%s]", serviceUnitId));
            }
            department = serviceUnitOptional.get();
            employeeDepartment.setServiceUnitName(serviceUnitOptional.get().getDepartmentName());
            
        }
        Optional<EmployeeDepartment> item = grantServiceUnitRepository.findFirstByUserAndDepartment(user, department);
        if(item.isPresent()) {
        	return item.get();
        }
        return employeeDepartmentRepository.save(employeeDepartment);*/
        return null;
        
    }
    
    public EmployeeDepartmentDto getEmployeeDepartmentById(String id) {
        Optional<EmployeeDepartment> employeeDepartmentOptional = employeeDepartmentRepository.findById(id);
        if (!employeeDepartmentOptional.isPresent()) {
            throw new NotFoundException(String.format("Grant service unit not found with id [%s]", id));
        }
        return employeeDepartmentOptional.map(edo -> new ModelMapper()
                .map(edo, EmployeeDepartmentDto.class))
            .orElse(new EmployeeDepartmentDto());
    }
    
    public EmployeeDepartment updateEmployeeDepartment(String id, EmployeeDepartmentDto employeeDepartmentDto) throws Exception{
        /*EmployeeDepartment employeeDepartment = employeeDepartmentRepository.findById(id).orElseThrow(()->new Exception("Not found"));
        if (Objects.nonNull(grantServiceUnitDto.getUserId())) {
            Optional<PatientAccount> userOptional = userRepository.findById(grantServiceUnitDto.getUserId());
            if (!userOptional.isPresent()) {
                throw new NotFoundException(String
                        .format("PatientAccount not found with id [%s]", grantServiceUnitDto.getUserId()));
            }
            employeeDepartment.setPatientAccount(userOptional.get());
            grantServiceUnitDto.setUsername(userOptional.get().getUsername());
        }
        if (Objects.nonNull(grantServiceUnitDto.getDepartmentId())) {
            Optional<Department> serviceUnitOptional = departmentRepository.findById(grantServiceUnitDto.getDepartmentId());
            if (!serviceUnitOptional.isPresent()) {
                throw new NotFoundException(String
                        .format("Service unit not found with id [%s]", grantServiceUnitDto.getDepartmentId()));
            }
            employeeDepartment.setDepartment(serviceUnitOptional.get());
            grantServiceUnitDto.setServiceUnitName(serviceUnitOptional.get().getDepartmentName());
        }
        employeeDepartment.setDefaultInd(grantServiceUnitDto.getDefaultInd() != null ?
                    grantServiceUnitDto.getDefaultInd() : null);
        employeeDepartment.setSampleReceiveInd(grantServiceUnitDto.getSampleReceiveInd() != null ?
                    grantServiceUnitDto.getDefaultInd() : null);
        employeeDepartment.setSaveInd(grantServiceUnitDto.getSaveInd() != null ?
                    grantServiceUnitDto.getSaveInd() : null);
        employeeDepartment.setVerifyInd(grantServiceUnitDto.getVerifyInd() != null ?
                    grantServiceUnitDto.getVerifyInd() : null);
        employeeDepartment.setFinalizeInd(grantServiceUnitDto.getFinalizeInd() != null ?
                    grantServiceUnitDto.getFinalizeInd() : null);
        employeeDepartment.setPreviewInd(grantServiceUnitDto.getPreviewInd() != null ?
                    grantServiceUnitDto.getFinalizeInd() : null);
        employeeDepartment.setPrintFinalInd(grantServiceUnitDto.getPrintFinalInd() != null ?
                    grantServiceUnitDto.getPrintFinalInd() : null);
        employeeDepartment.setResultEditInd(grantServiceUnitDto.getResultEditInd() != null ?
                    grantServiceUnitDto.getResultEditInd() : null);
        employeeDepartment.setAllSuInd(grantServiceUnitDto.getAllSuInd() != null ?
                    grantServiceUnitDto.getAllSuInd() : null);
        employeeDepartment.setUsername(grantServiceUnitDto.getUsername() !=null ?
                    grantServiceUnitDto.getUsername() : null);
        employeeDepartment.setServiceUnitName(grantServiceUnitDto.getServiceUnitName() != null ?
                    grantServiceUnitDto.getServiceUnitName() : null);
        return grantServiceUnitRepository.save(employeeDepartment);*/
        //adminServiceProxyImpl.updateEmployeeDepartmentAttribute(employeeDepartment.getPatientAccount());
        return null;
    }
    
    public EmployeeDepartment updateEmployeeDepartment(String id) {
        EmployeeDepartment employeeDepartment = employeeDepartmentRepository
            .findById(id)
            .orElseThrow(()->new NotFoundException(String.format("Grant service unit not found with id [%s]", id) ));
        employeeDepartment.setStatus(0);
        //adminServiceProxyImpl.updateEmployeeDepartmentAttribute(employeeDepartment.getPatientAccount());
        return employeeDepartmentRepository.save(employeeDepartment);
    }
    
    public List<EmployeeDepartmentDto> getAllEmployeeDepartment() {
        return employeeDepartmentRepository.findAll().stream()
            .map(ed -> new ModelMapper().map(ed, EmployeeDepartmentDto.class))
            .collect(Collectors.toList());
    }
    
    public Page<EmployeeDepartment> getAllEmployeeDepartment(String searchTerm, int page, int size) {
        /*final QGrantServiceUnit userDepartment = QGrantServiceUnit.grantServiceUnit;
        BooleanBuilder whereCondition = new BooleanBuilder();
        userDepartment.status.eq(1);
        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(userDepartment.user.username.containsIgnoreCase(searchTerm));
            whereCondition.or(userDepartment.user.email.containsIgnoreCase(searchTerm));
            whereCondition.or(userDepartment.department.departmentName.containsIgnoreCase(searchTerm));
            whereCondition.or(userDepartment.department.departmentUid.containsIgnoreCase(searchTerm));
        }
        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);
        query.from(userDepartment)
            .orderBy(userDepartment.user.email.asc())
            .where(whereCondition)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset());
        return new PageImpl<>(query.fetch(), pageable, query.fetchCount()) ;*/
        return null;
    }
    
    
    /*public List<GrantServiceUnitDto> getAllServiceUnitByUserId(Long userId) {
        return grantServiceUnitRepository
            .findAllByUserIdAndStatus(userId, 1).stream()
            .map(gsu -> new ModelMapper().map(gsu, GrantServiceUnitDto.class))
            .collect(Collectors.toList());
    }*/
    
    
}
