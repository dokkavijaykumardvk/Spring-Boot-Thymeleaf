package com.Vijay.Client_Hub.Security;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.Vijay.Client_Hub.model.User;
import com.Vijay.Client_Hub.repo.UserRepo;
@Service
public class ClientUserDetailsService implements UserDetailsService {
	
	@Autowired
	private UserRepo userRepo;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		User user = userRepo.findByEmail(email)
				.orElseThrow(() ->
							new UsernameNotFoundException("User Not Found"));
		return new org.springframework.security.core.userdetails.
													User(user.getEmail(), user.getPassword(),
				Collections.singleton(new SimpleGrantedAuthority(user.getRole())));
	}

}
