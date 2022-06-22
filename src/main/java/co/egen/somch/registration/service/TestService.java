package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.dto.registration_service.EmployeeDepartmentDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.EmployeeDepartment;
import co.egen.somch.registration.entity.QDepartment;
import co.egen.somch.registration.entity.QEmployeeDepartment;
import co.egen.somch.registration.repository.DepartmentRepository;
import co.egen.somch.registration.service.common.EntityValidationService;
import co.egen.somch.registration.service.transform.TestTransformService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class TestService {
    
    private final EntityManager entityManager;
    private final DepartmentRepository departmentRepository;
    private final EntityValidationService entityValidationService;
    private final ModelMapper modelMapper2;
    
    @Transactional
    public List<DepartmentDto> getDepartmentTest2(Integer v) {
        try {
            final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
            final QDepartment d = QDepartment.department;
            final JPAQuery<Department> query = new JPAQuery<>(entityManager);
            
            List<Department> departmentList= query.from(d)
                .leftJoin(d.employeeDepartmentList, ed)
                .fetch();
            if(v == 1){
                return TestTransformService.mapDepartmentDtoByModelMapper(departmentList);
            }else if(v == 2){
                return TestTransformService.mapDepartmentDtoByBeanUtil(departmentList);
            }else if(v == 3){
                return TestTransformService.mapDepartmentDtoByJackson(departmentList);
            }
            
            return null;
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("");
        }
    }
    
    
    @Transactional
    public List<EmployeeDepartmentDto> getEmployeeDepartmentTest3(Integer v) {
      
        try {
            final QEmployeeDepartment ed = QEmployeeDepartment.employeeDepartment;
            final QDepartment d = QDepartment.department;
            final JPAQuery<EmployeeDepartment> query = new JPAQuery<>(entityManager);
            
            List<EmployeeDepartment> employeeDepartmentList = query
                .from(ed)
                .leftJoin(ed.department, d).fetch();
    
            if(v == 1){
                return TestTransformService.mapEmployeeDepartmentDtoByModelMapper(employeeDepartmentList);
            }else if(v == 2){
                return TestTransformService.mapEmployeeDepartmentDtoByBeanUtil(employeeDepartmentList);
            }else if(v == 3){
                return TestTransformService.mapEmployeeDepartmentDtoByJackson(employeeDepartmentList);
            }
            
            return null;
            
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("");
        }
    }
    
    
 
    
    
}
