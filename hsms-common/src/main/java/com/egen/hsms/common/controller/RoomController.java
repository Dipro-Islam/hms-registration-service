package com.egen.hsms.common.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.dto.LookupDto;
import com.egen.hsms.common.dto.LookupListDto;
import com.egen.hsms.common.dto.RoomDto;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.RoomService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@ApiController
public class RoomController {

    private static final Logger logger = LoggerFactory.getLogger(RoomController.class);


    private final RoomService roomService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public RoomController(RoomService roomService,
                          ApiResponseEntityFactory responseFactory) {
        this.roomService = roomService;
        this.responseFactory = responseFactory;
    }


    @PostMapping("/setup/room")
    public ResponseEntity<?> save(@RequestBody RoomDto roomDto) {

        try {
            roomService.createNewRoom(roomDto);
            return responseFactory.saveResponse("room save success");
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in Lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/room/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            RoomDto roomDto = roomService.getRoomById(id);
            return responseFactory.getResponse(roomDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in getting room info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/room/uid/{uid}")
    public ResponseEntity<?> getByUid(@PathVariable("uid") String uid) {

        try {
            RoomDto roomDto = roomService.getRoomByUid(uid);
            return responseFactory.getResponse(roomDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in getting room info by uid {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }
}
