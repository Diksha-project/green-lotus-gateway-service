package com.gateway.service.gateway_service.service;

import java.util.List;

import com.gateway.service.gateway_service.entity.User;
import com.gateway.service.gateway_service.model.LoginRequest;
import com.gateway.service.gateway_service.model.UserRequest;

public interface UserService {
	
	List<User> getAllUser();
	
	User getByUsername(String UserId) throws Exception;
	
	String createNewUser(UserRequest userRequest) throws Exception;

	String loginUser(LoginRequest loginRequest) throws Exception;
	
	
	 

}
