package co.egen.somch.registration.entity;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DepartmentTest {
	
	Department department;
	
	@BeforeEach
	void setUp() {
		department = new Department();
	}
	
	
	@Test
	public void getId() {
		String id = "1";
		department.setId("2");
		assertEquals(id, department.getId());
	}
	
	@AfterEach
	void after() {
	
	}
}
