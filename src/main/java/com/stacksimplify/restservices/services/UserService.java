package com.stacksimplify.restservices.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stacksimplify.restservices.entities.User;
import com.stacksimplify.restservices.exceptions.UserExistsExceptions;
import com.stacksimplify.restservices.exceptions.UserNotFoundException;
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
	
	public User createUser(User user) throws UserExistsExceptions {
	 User existingUser = userRepository.findByUserName(user.getUserName());
	 
	 if(existingUser != null) {
		 throw new UserExistsExceptions("User already exists in repository");
	 }
	 return userRepository.save(user);
	}
	
	//getUserById
	public Optional<User> getUserById(Long id) throws UserNotFoundException{
		Optional<User> user = userRepository.findById(id);
		if(!user.isPresent()) {
			throw new UserNotFoundException("User Not found in user repository");
		}
		return user;
	}
	
	public User updateUSerById(String lastName, User user) {
		user.setLastName(lastName);
		return userRepository.save(user);
	}
	
	public void deleteUserById(Long id) throws UserNotFoundException {
		Optional<User> userRetreived = getUserById(id);
		if((userRetreived.get().getId()) != null) {
			userRepository.deleteById(id);
		}
	}
	
	public User getUserByUserName(String userName) {
		return userRepository.findByUserName(userName);
	}
}
