package com.stackly.orderService.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order {
	
	private Long orderId;
	
	private String productName;
	
	private Double amount;
	
	private Long userId;

}
