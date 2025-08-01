package com.gateway.service.gateway_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
	
	@GetMapping("/")
    ResponseEntity<String> getHome(){
		
		return new ResponseEntity<>("This is Gateway Service", HttpStatus.OK);	
	
		
	}

}
