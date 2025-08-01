package com.gateway.service.gateway_service.model;


import jakarta.annotation.Nonnull;
//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class UserRequest {
	
	@Nonnull
    private String username;
	
	@Nonnull
    private String name;
    
	@Nonnull
    private String mobile;  

	@Nonnull
    private String email;  
	@Nonnull
    private String password;  

}
