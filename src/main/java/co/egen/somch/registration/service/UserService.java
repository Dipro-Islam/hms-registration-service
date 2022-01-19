package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.dto.UserDto;
import co.egen.somch.registration.entity.User;
import co.egen.somch.registration.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService( UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    public Page<UserDto> findAll(){
    	return userRepository.findAll(PageRequest.of(0, 10))
    						   .map(obj->new ModelMapper().map(obj, UserDto.class));
    }

    public List<UserDto> getActiveUserList() {
        /*return userRepository.findAllByStatus(1).stream()
                .map(user -> new ModelMapper().map(user, UserDto.class))
                .collect(Collectors.toList());*/
        return null;
    }

    public void changeUserStatus(String id) {
        Optional<User> userOptional = userRepository.findById(id);
        if(userOptional.isPresent()) {
            throw new NotFoundException(String.format("User not found with id [%s]", id));
        }
        userOptional.ifPresent(user -> {
            user.setEnabled(false);
            userRepository.save(user);
        });
    }
    
    public User validateUser(String userId) {
        return userRepository.findById(userId)
            .orElseThrow(() -> new NotFoundException(String.format("Lookup Map pk1 not found with id [%s]", userId)));
    }

}
