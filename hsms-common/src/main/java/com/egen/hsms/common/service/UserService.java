package com.egen.hsms.common.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.egen.hsms.common.dto.UserDto;
import com.egen.hsms.common.mapper.SimpleUserConverter;
import com.egen.hsms.common.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final SimpleUserConverter commonMapper;

    @Autowired
    public UserService( UserRepository userRepository ,
    					SimpleUserConverter commonMapper) {
        this.userRepository = userRepository;
        this.commonMapper = commonMapper;
    }
    
    public Page<UserDto> findAll() throws Exception{
    	
    	return userRepository.findAll(PageRequest.of(0, 10))
    						   .map(obj->commonMapper.convert(obj) );
    	
		
    }

    
}
