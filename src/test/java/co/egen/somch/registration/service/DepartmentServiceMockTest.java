package co.egen.somch.registration.service;

import co.egen.somch.registration.dto.DepartmentDto;
import co.egen.somch.registration.entity.Department;
import co.egen.somch.registration.repository.DepartmentRepository;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;

import javax.persistence.EntityManager;
import java.util.Optional;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.mockito.Mockito.*;

public class DepartmentServiceMockTest {
	
	/*@Autowired
	private DepartmentService departmentService;
	
	@Autowired
	private DepartmentRepository departmentRepository;
	
	@Mock
	private Department department;
	
	@Mock
	private DepartmentDto departmentDto;
	
	@Test
	public void shouldReturnProduct_whenGetProductByIdIsCalled(){
		when(departmentRepository.findById("")).thenReturn(Optional.of(departmentDto));
		DepartmentDto departmentDto2 = departmentService.getDepartmentById("");
		assertThat(departmentDto2, is(equalTo(departmentDto)));
	}
	
	@Test
	public void shouldReturnProduct_whenSaveProductIsCalled() {
		when(departmentRepository.save(department)).thenReturn(department);
		Department savedProduct = departmentService.saveDepartment(department);
		assertThat(savedProduct, is(equalTo(department)));
	}
	@Test
	public void shouldCallDeleteMethodOfProductRepository_whenDeleteProductIsCalled()  {
		doNothing().when(departmentRepository).deleteById("5");
		DepartmentRepository my = Mockito.mock(DepartmentRepository.class);
		departmentService.disableDepartment("5");
		verify(departmentRepository, times(1)).deleteById("5");
	}*/
}
