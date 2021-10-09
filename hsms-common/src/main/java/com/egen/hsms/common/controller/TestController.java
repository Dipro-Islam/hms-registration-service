package com.egen.hsms.common.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.egen.hsms.common.model.UserAttribute;
import com.egen.hsms.common.proxy.AdminServiceProxy;


@RestController
public class TestController {
	
	@Autowired
	private AdminServiceProxy client;
	
	@GetMapping("/test")
    public ResponseEntity<?> getRegistration() {

        try {
        	ResponseEntity<Object> res = client.updateUserInof(new UserAttribute());
            return ResponseEntity.ok(res);

        } catch (Exception e) {
            return ResponseEntity.ok(e.getMessage());
        }

    }

    @GetMapping("/hello")
    public ResponseEntity<?> getText() {

        try {
            return ResponseEntity.ok("message");

        } catch (Exception e) {
            return ResponseEntity.ok(e.getMessage());
        }

    }

}
