package com.gateway.service.gateway_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.gateway.service.gateway_service.entity.User;
import com.gateway.service.gateway_service.model.LoginRequest;
import com.gateway.service.gateway_service.model.UserRequest;
import com.gateway.service.gateway_service.repo.UserRepo;
import com.gateway.service.gateway_service.springsecurity.CustomUserDetailServiceForSpringSecurity;
import com.gateway.service.gateway_service.springsecurity.JwtService;

import ch.qos.logback.classic.Logger;
import jakarta.transaction.Transactional;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtService jwtService;
	
	@Autowired
	private CustomUserDetailServiceForSpringSecurity customUserDetailServiceForSpringSecurity;
	
	@Autowired
	private  AuthenticationManager authenticationManager;
	

	@Override
	public List<User> getAllUser() {
		// TODO Auto-generated method stub
		return userRepo.findAll();
	}

	
    
	@Transactional
	@Override
	public String createNewUser(UserRequest userRequest) throws Exception {
		// TODO Auto-generated method stub
		String result = null;
		User ur = 	userRepo.findByUsername(userRequest.getUsername());
		if(ur == null) {
			
			 User newUser= new User();
			 newUser.setUsername(userRequest.getUsername());
			 newUser.setName(userRequest.getName());
			 newUser.setMobile(userRequest.getMobile());
			 newUser.setEmail(userRequest.getEmail());
			 newUser.setPassword(passwordEncoder.encode(userRequest.getPassword()));
			// newUser.setPassword(userRequest.getPassword());
			 newUser.setCreatedBy("System");
			 newUser.setLastModifiedBy("System");
			 userRepo.save(newUser);
			 result = "User Has Been Created Successfully" +newUser.getId();
			 
		}else {
			throw new Exception("provided username already exist");
		}
		return result;
	}

	@Override
	public User getByUsername(String username) throws Exception {
		// TODO Auto-generated method stub
		User user = 	userRepo.findByUsername(username);
		
		if(user == null) {
			
			throw new Exception("provided username does not exist");
			
		}
		
		return user;
	}



	@Override
	public String loginUser(LoginRequest loginRequest) throws Exception {
		
		// TODO Auto-generated method s
      
		
      Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUsername(),loginRequest.getPassword()));
      UserDetails userDetails = customUserDetailServiceForSpringSecurity.loadUserByUsername(loginRequest.getUsername());
		if(authentication.isAuthenticated()) {
			
			
			String token = jwtService.generateToken(loginRequest.getUsername());
			return token;
		}
		return "User Auntication failed";
	}

}
