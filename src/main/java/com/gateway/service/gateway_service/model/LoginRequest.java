package com.gateway.service.gateway_service.model;

//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequest {
	
	@NonNull
	private String username;
	
	@NonNull
	private String password;

}
