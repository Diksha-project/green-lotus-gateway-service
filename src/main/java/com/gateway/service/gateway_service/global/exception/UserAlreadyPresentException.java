package com.gateway.service.gateway_service.global.exception;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Component
@AllArgsConstructor
@NoArgsConstructor
public class UserAlreadyPresentException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	 private String ErrorCode;
	 private String ErrorMessage;

}

