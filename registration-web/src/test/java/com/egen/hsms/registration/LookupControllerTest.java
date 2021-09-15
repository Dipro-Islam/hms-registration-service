package com.egen.hsms.registration;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import java.util.Collections;

import org.junit.Ignore;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.egen.hsms.common.controller.LookupController;
import com.egen.hsms.common.entity.Lookup;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.repository.LookupRepository;
import com.egen.hsms.common.service.LookupService;
import com.fasterxml.jackson.databind.ObjectMapper;


@ExtendWith(MockitoExtension.class)
public class LookupControllerTest {
	
	private MockMvc mvc;

    @Mock
    private LookupRepository repository;
    
    @Mock
    ApiResponseEntityFactory responseFactory;
    
    @Mock
    LookupService lookupService;
    
    @InjectMocks
    private LookupController controller;

    // This object will be magically initialized by the initFields method below.
    private JacksonTester<Lookup> jsonSuperHero;
    
    @BeforeEach
    public void setup() {
        // We would need this line if we would not use the MockitoExtension
        // MockitoAnnotations.initMocks(this);
        // Here we can't use @AutoConfigureJsonTesters because there isn't a Spring context
        JacksonTester.initFields(this, new ObjectMapper());
        mvc = MockMvcBuilders.standaloneSetup(controller)
               // .setControllerAdvice(new SuperHeroExceptionHandler())
               // .addFilters(new SuperHeroFilter())
                .build();
    }
    
    @Ignore
    @Test
    public void canRetrieveByIdWhenDoesNotExist() throws Exception {
        // given
    	Mockito.when(repository.findAll()).thenReturn(Collections.emptyList());

        // when
        MockHttpServletResponse response = mvc.perform(
                get("/v1/setup/all")
                        .accept(MediaType.APPLICATION_JSON))
                .andReturn().getResponse();

        // then
        assertThat(response.getStatus()).isEqualTo(HttpStatus.OK);
        assertThat(response.getContentAsString()).isEmpty();
        
      /*  
        MvcResult mvcResult = mockMvc.perform(
				MockMvcRequestBuilders.get("v1/setup/all")
				.accept(MediaType.APPLICATION_JSON)
				).andReturn();
		
		System.out.println(mvcResult.getResponse());
		
		Mockito.verify(lookupRepository.findAll());*/
    }


}
