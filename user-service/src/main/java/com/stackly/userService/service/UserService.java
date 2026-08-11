package com.stackly.userService.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.stackly.userService.dto.UserResponseDto;
import com.stackly.userService.exception.UserNotFoundException;
import com.stackly.userService.model.User;

@Service
public class UserService {
	
	private final Map<Long, User> users = new HashMap<>();
	
	public UserService() {
		users.put(1L, new User(1L, "Ali", "shaik12@gmail.com"));
		users.put(2L, new User(2L, "Nayab", "nayab13@gmail.com"));
	}
	
	public UserResponseDto getUserById(Long userId) {
		
		User user = users.get(userId);
				
				
		if(user == null) {
		   throw new UserNotFoundException(
				   "User not found with id "+userId);
		}
		
		return new UserResponseDto(
				user.getUserId(),
				user.getUserName(),
				user.getEmail());
		
	}

}
