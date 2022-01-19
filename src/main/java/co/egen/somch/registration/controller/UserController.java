package co.egen.somch.registration.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.registration.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api/v1/registration/user", produces = {"application/json"})
@Slf4j
public class UserController {
    
    private final UserService userService;
    private final ApiResponseEntityFactory responseFactory;
    
    @Autowired
    public UserController(
        UserService userService,
        ApiResponseEntityFactory responseFactory) {
        this.userService = userService;
        this.responseFactory = responseFactory;
    }
    
    @GetMapping()
    public ResponseEntity<?> getUserList() {
        try {
            return responseFactory.getResponse(userService.getActiveUserList());
        } catch (Exception e) {
            log.error("Error in active user list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        try {
            userService.changeUserStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in deleting user {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
    
}
