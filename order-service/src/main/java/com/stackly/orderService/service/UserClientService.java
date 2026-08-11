package com.stackly.orderService.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.stackly.orderService.dto.UserDto;

@Service
public class UserClientService {
	
	private final RestClient restClient;
	
	@Value("${user.service.url}")
	private String userServiceUrl;
	
	public UserClientService() {
		this.restClient = RestClient.create();
	}
	
	public UserDto getUserById(Long userId) {
		return restClient.get()
				.uri(userServiceUrl+"/users/"+userId)
				.retrieve()
				.body(UserDto.class);
	}

}
