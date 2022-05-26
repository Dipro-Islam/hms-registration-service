package co.egen.somch.registration.service.transform;

import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.dto.EmployeeDepartmentDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.entity.EmployeeDepartment;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.databind.ser.FilterProvider;
import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.BeanUtils;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class TestTransformService {
    
    
    public static List<DepartmentDto> mapDepartmentDtoByModelMapper(List<Department> departmentList){
        try {
            ModelMapper modelMapper = new ModelMapper();
            modelMapper.getConfiguration().setAmbiguityIgnored(true);
            modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);
            /*modelMapper.getConfiguration().setPropertyCondition(new Condition<Object, Object>() {
                public boolean applies(MappingContext<Object, Object> context) {
                    return !(context.getSource() instanceof PersistentCollection);
                }
            });*/
            modelMapper.getConfiguration().setPreferNestedProperties(false);
            return departmentList.stream()
                .map(dept-> modelMapper.map(dept,DepartmentDto.class))
                .collect(Collectors.toList());
    
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("");
        }
    }
    
    public static List<DepartmentDto> mapDepartmentDtoByBeanUtil(List<Department> departmentList){
        try {
            return departmentList.stream().map(dept->{
                var departmentDto = new DepartmentDto();
                BeanUtils.copyProperties(dept, departmentDto);
                return departmentDto;
            }).collect(Collectors.toList());
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("");
        }
    }
    
    public static List<DepartmentDto> mapDepartmentDtoByJackson(List<Department> departmentList){
        try {
            return departmentList.stream().map(dept->{
                //ObjectMapper mapper1 = new ObjectMapper();
                ObjectMapper mapper1 = JsonMapper.builder()
                    .findAndAddModules()
                    .build();
    
                SimpleBeanPropertyFilter simpleBeanPropertyFilter = SimpleBeanPropertyFilter.serializeAllExcept("createdDate","lastModifiedDate");
                FilterProvider filters = new SimpleFilterProvider().addFilter("DepartmentDto", simpleBeanPropertyFilter);
                mapper1.setFilterProvider(filters);
                return  mapper1.convertValue(dept, DepartmentDto.class);
            }).collect(Collectors.toList());
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("");
        }
    }
    
    public static List<EmployeeDepartmentDto> mapEmployeeDepartmentDtoByModelMapper(List<EmployeeDepartment> employeeDepartmentList){
        try {
            ModelMapper modelMapper = new ModelMapper();
            /*modelMapper.getConfiguration().setAmbiguityIgnored(true);
            modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);*/
            /*modelMapper.getConfiguration().setPropertyCondition(new Condition<Object, Object>() {
                public boolean applies(MappingContext<Object, Object> context) {
                    return !(context.getSource() instanceof PersistentCollection);
                }
            });*/
            //modelMapper.getConfiguration().setPreferNestedProperties(false);
            
            return employeeDepartmentList.stream().map(e -> modelMapper.map(e, EmployeeDepartmentDto.class)).collect(Collectors.toList());
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("");
        }
    }
    
    public static List<EmployeeDepartmentDto> mapEmployeeDepartmentDtoByBeanUtil(List<EmployeeDepartment> employeeDepartmentList){
        try {
            ModelMapper modelMapper = new ModelMapper();
            /*modelMapper.getConfiguration().setAmbiguityIgnored(true);
            modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);*/
            /*modelMapper.getConfiguration().setPropertyCondition(new Condition<Object, Object>() {
                public boolean applies(MappingContext<Object, Object> context) {
                    return !(context.getSource() instanceof PersistentCollection);
                }
            });*/
            //modelMapper.getConfiguration().setPreferNestedProperties(false);
            
            return employeeDepartmentList.stream().map(e -> modelMapper.map(e, EmployeeDepartmentDto.class)).collect(Collectors.toList());
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("");
        }
    }
    
    public static List<EmployeeDepartmentDto> mapEmployeeDepartmentDtoByJackson(List<EmployeeDepartment> employeeDepartmentList){
        try {
            ModelMapper modelMapper = new ModelMapper();
            /*modelMapper.getConfiguration().setAmbiguityIgnored(true);
            modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);*/
            /*modelMapper.getConfiguration().setPropertyCondition(new Condition<Object, Object>() {
                public boolean applies(MappingContext<Object, Object> context) {
                    return !(context.getSource() instanceof PersistentCollection);
                }
            });*/
            //modelMapper.getConfiguration().setPreferNestedProperties(false);
            
            return employeeDepartmentList.stream().map(e -> modelMapper.map(e, EmployeeDepartmentDto.class)).collect(Collectors.toList());
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("");
        }
    }
    
}
