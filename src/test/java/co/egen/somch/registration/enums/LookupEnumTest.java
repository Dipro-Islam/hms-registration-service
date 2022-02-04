package co.egen.somch.registration.enums;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LookupEnumTest {
	
	@BeforeEach
	void setUp() {
	}
	
	@Test
	public void keyTest() {
		assertEquals("GENDER", LookupEnum.getEnum("GENDER").getKey());
	}
	
	@Test
	public void valueTest() {
		assertEquals("gender", LookupEnum.getEnum("GENDER").getValue());
	}
	
	@Test
	public void test1() {
		String key = "GENDER";
		LookupEnum le =LookupEnum.getEnum(key);
		assertEquals(key, le.getKey());
	}
	
	@AfterEach
	void after() {
	}
	
}
