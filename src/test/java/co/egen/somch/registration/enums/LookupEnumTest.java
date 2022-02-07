package co.egen.somch.registration.enums;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class LookupEnumTest {
	
	@BeforeEach
	void setUp() {
	}
	
	@Test
	public void keyTest() {
		assertEquals("GENDER", LookupEnum.GENDER.toString());
	}
	
	@Test
	public void valueTest() {
		assertEquals("gender", LookupEnum.GENDER.getValue());
	}
	
	@Test
	public void valueTest2() {
		assertEquals("GENDER", LookupEnum.getEnumByValue("gender").toString());
	}
	
	@Test
	public void valueTest3() {
		assertNull(LookupEnum.getEnumByValue("abcd"));
	}
	
	@AfterEach
	void after() {
	}
	
}
