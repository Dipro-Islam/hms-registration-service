package co.egen.somch.registration.enums;

import co.egen.somch.common.exception.InvalidEnumKeyException;
import co.egen.somch.common.exception.InvalidEnumValueException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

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
	public void valueTest4() {
		assertEquals("GENDER", LookupEnum.getEnumByKey("GENDER").toString());
	}
	
	@Test
	public void valueTest5() {
		InvalidEnumKeyException iece = assertThrows(InvalidEnumKeyException.class, () -> {
			LookupEnum.getEnumByKey("abcd");
		});
		
		assertEquals("Invalid Enum key exception", iece.getMessage());
	}
	
	@Test
	public void valueTest6() {
		
		InvalidEnumValueException iece = assertThrows(InvalidEnumValueException.class, () -> {
			LookupEnum.getEnumByValue("abcd");
		});
		
		assertEquals("Invalid Enum value exception", iece.getMessage());
		
		// assertNull(LookupEnum.getEnumByValue("abcd"));
	}
	
	@AfterEach
	void after() {}
	
}
