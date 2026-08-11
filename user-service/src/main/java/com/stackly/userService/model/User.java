package com.stackly.userService.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class User {
	
	private Long userId;
	
	private String userName;
	
	private String email;

}
