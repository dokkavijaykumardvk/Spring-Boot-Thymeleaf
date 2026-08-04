package com.Vijay.Client_Hub.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Vijay.Client_Hub.model.User;

public interface UserRepo extends JpaRepository<User, Integer> {
	
	public abstract Optional<User> findByEmail(String email);
	public abstract boolean existsByEmail(String email);
  
}
