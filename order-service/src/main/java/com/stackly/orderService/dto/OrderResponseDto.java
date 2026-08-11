package com.stackly.orderService.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDto {
	
	private Long orderId;
	
	private String productName;
	
	private Double amount;
	
	private UserDto user;

}
