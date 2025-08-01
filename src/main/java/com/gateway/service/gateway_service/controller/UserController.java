package com.gateway.service.gateway_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gateway.service.gateway_service.entity.User;
import com.gateway.service.gateway_service.model.LoginRequest;
import com.gateway.service.gateway_service.model.UserRequest;
import com.gateway.service.gateway_service.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController extends Exception{
	
	 @Autowired
	 private UserService userService;
	  
	 @PostMapping("/register")
	  ResponseEntity<String> CreateUser(@RequestBody UserRequest userRequest) throws Exception{
		
		String  res = userService.createNewUser(userRequest);
		
	    return new ResponseEntity<>(res, HttpStatus.CREATED);	
		
	}
	 
	 @PostMapping("/login")
	  ResponseEntity<String> CreateUser(@RequestBody LoginRequest loginRequest) throws Exception{
		
		String  res = userService.loginUser(loginRequest);
		
	    return new ResponseEntity<>(res, HttpStatus.CREATED);	
		
	}
    
	 
	 @GetMapping("/")
	  ResponseEntity<List<User>> GetAllUser() {
		
		List<User> userList =  userService.getAllUser();
		
	    return new ResponseEntity<>(userList, HttpStatus.OK);	
		
	}
	 
	 @GetMapping("/{username}")
	  ResponseEntity<User> GetUser(@PathVariable String username) throws Exception {
		
		User user =  userService.getByUsername(username);
		
	    return new ResponseEntity<>(user, HttpStatus.OK);	
		
	}
}
