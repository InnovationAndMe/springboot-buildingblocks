package com.stacksimplify.restservices.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stacksimplify.restservices.entities.User;
import com.stacksimplify.restservices.repositories.UserRepository;

import io.micrometer.common.util.StringUtils;

@Service
public class UserService {
	
	//Autowire the user repository
	
	@Autowired
	private UserRepository userRepository;
	
	//getAllUsers method
	public List<User> getAllUsers(){
		return userRepository.findAll();
	}
	
	public User createUser(User user) {
	 return userRepository.save(user);
	}
	
	//getUserById
	public Optional<User> getUserById(Long id) {
		Optional<User> user = userRepository.findById(id);
		return user;
	}
	
	public User updateUSerById(String lastName, User user) {
		user.setLastName(lastName);
		return userRepository.save(user);
	}
	
	public void deleteUserById(Long id) {
		Optional<User> userRetreived = getUserById(id);
		if((userRetreived.get().getId()) != null) {
			userRepository.deleteById(id);
		}
	}
	
	public User getUserByUserName(String userName) {
		return userRepository.findByUserName(userName);
	}
}
