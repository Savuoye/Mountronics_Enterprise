package com.mountronics.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.mountronics.entity.User;
import com.mountronics.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
public class CustomUserDetailsService implements UserDetailsService{

	private final UserRepository repository;
	
	public CustomUserDetailsService(UserRepository repository) {
		super();
		this.repository = repository;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		User user = repository.findByUsername(username)
				.orElseThrow(()-> new UsernameNotFoundException("User Not Found"));
		return org.springframework.security.core.userdetails.User
				.withUsername(user.getUsername()).password(user.getPassword())
				.roles(user.getRole().getRoleName().name()).build();
	}

}
