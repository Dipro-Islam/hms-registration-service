package com.egen.hsms.common.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.dto.UserDto;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@ApiController
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(ServiceUnitController.class);

    private final UserService userService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public UserController(UserService userService,
                          ApiResponseEntityFactory responseFactory) {
        this.userService = userService;
        this.responseFactory = responseFactory;
    }

    @GetMapping("/setup/users/active")
    public ResponseEntity<?> getActiveUserList() {

        try {
            List<UserDto> activeUserList = userService.getActiveUserList();
            return responseFactory.getResponse(activeUserList);
        } catch (Exception e) {
            logger.error("Error in active user list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }
}
