package com.egen.hsms.registration;

import java.util.Collection;
import java.util.Collections;

import org.junit.Ignore;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.egen.hsms.common.repository.LookupRepository;


@RunWith(SpringRunner.class)
@WebMvcTest
@AutoConfigureMockMvc
public class RegistrationApplicationMockTest {
	
	@Autowired
	MockMvc mockMvc;
	
	@MockBean
	LookupRepository lookupRepository;
	
	@Test
	@Ignore
	public void contextLoad() throws Exception {
		
		Mockito.when(lookupRepository.findAll()).thenReturn(Collections.emptyList());
		
		MvcResult mvcResult = mockMvc.perform(
				MockMvcRequestBuilders.get("v1/setup/all")
				.accept(MediaType.APPLICATION_JSON)
				).andReturn();
		
		System.out.println(mvcResult.getResponse());
		
		Mockito.verify(lookupRepository.findAll());
		
	}

}
