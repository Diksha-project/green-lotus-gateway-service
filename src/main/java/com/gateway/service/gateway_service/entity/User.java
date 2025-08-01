package com.gateway.service.gateway_service.entity;

import java.util.Date;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedBy;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
//import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@Table(name = "user")
@AllArgsConstructor
@NoArgsConstructor
public class User {
	
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //@Min(value = 101, message = "ID must start from 101")
    @Column(name = "id",nullable = false,unique = true)
    private Long id;

    @Column(name = "username", nullable = false, unique = true)
    private String username;  // Changed to String to allow alphanumeric IDs if needed

   
    @Column(name = "name", nullable = false)
    private String name;

    
    @Column(name = "mobile", nullable = false, unique = true)
    private String mobile;  

    
    @Column(name = "email", nullable = false, unique = true)
    private String email;  
  
    @Column(name = "password", nullable = false, unique = true)
    private String password; 
    
//    @Column(name = "password", nullable = false, unique = true)
//    private List<String> roles;

    @CreationTimestamp
    @Column(name = "created_date", updatable = false)
    private Date createdDate;

    @CreatedBy // Automatically sets the creator
    @Column(name = "created_by", updatable = false)
    private String createdBy;

    @UpdateTimestamp
    @Column(name = "last_modified")
    private Date lastModified;

    @Column(name = "last_modified_by")
    private String lastModifiedBy;
    
}
	
	


