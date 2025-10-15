package com.account.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.account.entity.User;
import com.account.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserService {

	private final UserRepository repository;

	public User createUser(User user) {
		return repository.save(user);
	}

	public List<User> getAllUsers() {
		return repository.findAll();
	}
	
	public User getUserById(int userid) {
		return repository.findById(userid).orElseThrow(()->new RuntimeException("User not fuond"));
	}
}
