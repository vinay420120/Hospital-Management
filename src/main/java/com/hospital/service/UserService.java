package com.hospital.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hospital.modal.AppUser;
import com.hospital.repository.UserRepository;

@Service
public class UserService {

	private final UserRepository repository;
	private final PasswordEncoder passwordEncoder;

	public UserService(UserRepository repository, PasswordEncoder passwordEncoder) {

		this.repository = repository;
		this.passwordEncoder = passwordEncoder;
	}

	public AppUser register(AppUser user) {
		System.err.println("in user service class");
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		
		return repository.save(user);
	}

}