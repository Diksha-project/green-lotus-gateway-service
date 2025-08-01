package com.gateway.service.gateway_service.springsecurity;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.gateway.service.gateway_service.entity.User;
import com.gateway.service.gateway_service.repo.UserRepo;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class CustomUserDetailServiceForSpringSecurity implements UserDetailsService {

		
		@Autowired
		UserRepo userRepo;
		
		@Override
		public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
			// TODO Auto-generated method stub
			
			Optional<User> userOptional = Optional.of(userRepo.findByUsername(username));
			
			User user = userOptional.get();
			
			if(user == null) {
				
				log.info("User Not Fount at our database"+username);
				throw new UsernameNotFoundException("User Not Fount at our database"+username);
			}
			
			return new UserPrinciple(user);
		}

	}
