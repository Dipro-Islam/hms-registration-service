package co.egen.somch.registration.service;


import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.repository.DepartmentRepository;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.MockitoJUnitRunner;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.mockito.Mockito.never;


public class DepartmentServiceTest {}


/*
@RunWith(MockitoJUnitRunner.class)
public class DepartmentServiceTest {
	@Spy
	private DepartmentService departmentService;
	@Mock
	private DepartmentRepository departmentRepository;
	@Mock
	private Department department;
	@Mock
	private DepartmentDto departmentDto;
	
	@Test(expected=NullPointerException.class)
	public void shouldThrowNullPointerException_whenGetProductByIdIsCalledWithoutContext() throws Exception {
		DepartmentDto departmentDtoDb = departmentService.getDepartmentById("");
		assertThat(departmentDtoDb, is(equalTo(departmentDto)));
	}
	
	public void shouldThrowNullPointerException_whenSaveProductIsCalledWithoutContext() throws Exception {
		Mockito.doReturn(department).when(departmentRepository).save(department);
		DepartmentDto savedDepartmentDto = departmentService.saveDepartment(departmentDto);
		assertThat(savedDepartmentDto, is(equalTo(department)));
	}
	
	@Test
	public void shouldVerifyThatGetProductByIdIsCalled() throws Exception {
		Mockito.doReturn(department).when(departmentService).getProductById(5);
		Department retrievedProduct = departmentService.getProductById(5);
		Mockito.verify(departmentService).getProductById(5);
	}
	@Test
	public void shouldVerifyThatSaveProductIsNotCalled() throws Exception {
		Mockito.doReturn(department).when(departmentService).getProductById(5);
		Department retrievedProduct = departmentService.getProductById(5);
		Mockito.verify(departmentService,never()).saveProduct(department);
	}
}*/
