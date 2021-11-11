package com.egen.hsms.common.controller;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import com.egen.hsms.annotation.ApiSetupController;
import com.egen.hsms.common.dto.UserRoomDto;
import com.egen.hsms.common.entity.UserRoom;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.proxy.AdminServiceProxyImpl;
import com.egen.hsms.common.service.UserRoomService;

@ApiSetupController
public class UserRoomController {

    private static final Logger logger = LoggerFactory.getLogger(UserRoomController.class);

    private final UserRoomService userRoomService;
    private final ApiResponseEntityFactory responseFactory;
    private final AdminServiceProxyImpl adminServiceProxyImpl;

    @Autowired
    public UserRoomController(UserRoomService userRoomService,
                              AdminServiceProxyImpl adminServiceProxyImpl,
                              ApiResponseEntityFactory responseFactory) {
        this.userRoomService = userRoomService;
        this.adminServiceProxyImpl = adminServiceProxyImpl;
        this.responseFactory = responseFactory;
    }


    @PostMapping("/user-room")
    @PreAuthorize("hasAnyRole('MANAGE_USER_ROOM')")
    public ResponseEntity<?> save(@Valid @RequestBody UserRoomDto userRoomDto) {

        try {
            logger.info("Saving user room info with user id [{}] and room id [{}]",
                    userRoomDto.getUserId(), userRoomDto.getRoomId());
            UserRoom userroom = userRoomService.create(userRoomDto);
            adminServiceProxyImpl.updateUserRoomAttribute(userroom.getUser());
            return responseFactory.saveResponse("user room save success");
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (IllegalArgumentException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.badRequest(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in User Room {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/user-room/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            return responseFactory.getResponse(userRoomService.getUserRoomById(id));
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in getting user room info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @PutMapping("/user-room/{id}")
    @PreAuthorize("hasAnyRole('MANAGE_USER_ROOM')")
    public ResponseEntity<?> update(@PathVariable Long id,
                                    @Valid @RequestBody UserRoomDto userRoomDto) {

        try {
            logger.info("update user room info with user id [{}] and room id [{}]",userRoomDto.getUserId(), userRoomDto.getRoomId());
            UserRoom userroom = userRoomService.update(id, userRoomDto);
            adminServiceProxyImpl.updateUserRoomAttribute(userroom.getUser());
            return responseFactory.updateResponse("user room updated success");
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (IllegalArgumentException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.badRequest(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("Error in User Room {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }

    @GetMapping("/user-room/state-change")
    public ResponseEntity<?> roomStateChange(
            @RequestParam Long roomId,
            @RequestParam Integer state) {
        try {
            return responseFactory.updateResponse("user room updated success",
                    userRoomService.roomStateChange(roomId, state));
        } catch (RuntimeException e) {
            e.printStackTrace();
            logger.error("Error in User Room {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }

    @GetMapping("/user-room-by-room-id")
    public ResponseEntity<?> getUserRoomByRoomId(@RequestParam Long roomId) {
        try {
            return responseFactory.getResponse(userRoomService.getUserRoomByRoomId(roomId));
        } catch (Exception e) {
            logger.error("Error in getting user room list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }
    }


    @DeleteMapping("/user-room/{id}")
    @PreAuthorize("hasAnyRole('MANAGE_USER_ROOM')")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {

        try {
            logger.info("Deleting user room with id [%s]", id);
            UserRoom userRoom = userRoomService.delete(id);
            adminServiceProxyImpl.updateUserRoomAttribute(userRoom.getUser());
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in user room delete {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/user-room-list")
    public ResponseEntity<?> getActiveList(@RequestParam(value = "searchTerm", required = false) String searchTerm,
                                           @RequestParam(value = "page", required = false) Integer page,
                                           @RequestParam(value = "size", required = false) Integer size) {

        try {
            logger.info("****** Getting user room list ******");
            return responseFactory.getResponse(userRoomService
                    .getAllUserRoom(searchTerm, page, size));
        } catch (Exception e) {
            logger.error("Error in getting user room list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }
}


