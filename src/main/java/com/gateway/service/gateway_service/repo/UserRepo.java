package com.gateway.service.gateway_service.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.gateway.service.gateway_service.entity.User;
import com.gateway.service.gateway_service.model.UserRequest;


@Repository
public interface UserRepo  extends JpaRepository<User, Long>{

	User findByUsername(String username);
	

}
