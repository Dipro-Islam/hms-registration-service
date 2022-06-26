package co.egen.somch.registration.enums;

import co.egen.somch.common.dto.registration_service.LookupEnumDto;
import co.egen.somch.common.enums.registration_service.LookupEnum;
import co.egen.somch.common.exception.InvalidEnumKeyException;
import co.egen.somch.common.exception.InvalidEnumValueException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

public class LookupEnumTest {
	
	@BeforeEach
	void setUp() {
	}
	
	@Test
	public void keyTest2() {
		LookupEnum.getAllEnumListInString().stream()
			.map(le -> { return new LookupEnumDto().setLookupName(le);})
			.collect(Collectors.toList());
		
		LookupEnum.getAllEnumListInString().stream()
			.forEach(e -> System.out.println(e));
		
		assertEquals("GENDER", LookupEnum.GENDER.toString());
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
