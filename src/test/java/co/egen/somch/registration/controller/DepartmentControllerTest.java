package co.egen.somch.registration.controller;

import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.service.DepartmentService;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.hasSize;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.reset;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.mockito.internal.verification.VerificationModeFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;


//@RunWith(SpringRunner.class)
//@WebMvcTest(value = DepartmentController.class, excludeAutoConfiguration = SecurityAutoConfiguration.class)
public class DepartmentControllerTest {
    
    /*@Autowired
    private MockMvc mvc;
    
    @MockBean
    private DepartmentService departmentService;
    
    @Before
    public void setUp() throws Exception {}
    
    
    @Test
    public void whenPostEmployee_thenCreateEmployee() throws Exception {
        Department department = new Department();
        department.setName("eye");
        DepartmentDto departmentDto = new DepartmentDto();
        given(departmentService.saveDepartment(Mockito.any())).willReturn(departmentDto);
        
        mvc.perform(post("/api/v1/department")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(toJson(department)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.data.name", is("eye")));
        
        verify(departmentService, VerificationModeFactory.times(1))
            .saveDepartment(Mockito.any());
        reset(departmentService);
    }*/
    
   /* @Test
    public void givenEmployees_whenGetEmployees_thenReturnJsonArray() throws Exception {
        Department d1 = new Department();
        Department d2 = new Department();
        Department d3 = new Department();
        
        List<Department> departmentList = Arrays.asList(d1, d2, d3);
        
        given(departmentService.getAllDepartmentList()).willReturn(departmentList);
        
        mvc.perform(get("/api/employees").contentType(MediaType.APPLICATION_JSON)).andExpect(status().isOk()).andExpect(jsonPath("$", hasSize(3))).andExpect(jsonPath("$[0].name", is(alex.getName()))).andExpect(jsonPath("$[1].name", is(john.getName())))
            .andExpect(jsonPath("$[2].name", is(d2.getName())));
        verify(departmentService, VerificationModeFactory.times(1)).getAllDepartmentList();
        reset(departmentService);
    }*/
    
    static byte[] toJson(Object object) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        return mapper.writeValueAsBytes(object);
    }
    
}
