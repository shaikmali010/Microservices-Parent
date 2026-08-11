package com.stackly.orderService.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.stackly.orderService.dto.OrderResponseDto;
import com.stackly.orderService.dto.UserDto;
import com.stackly.orderService.exception.OrderNotFoundException;
import com.stackly.orderService.model.Order;

@Service
public class OrderService {
	
	private final Map<Long, Order> orders = new HashMap<>();
	
	private final UserClientService userClientService;
	
	public OrderService(UserClientService userClientService) {
		
		this.userClientService = userClientService;   
		
		orders.put(1L, new Order(1L, "Laptop", 40000.0, 1L));
		
		orders.put(2L, new Order(2L, "Mobile", 3000.0, 2L));
	}
	
	public OrderResponseDto getOrderDetails(Long orderId) {
		Order order = orders.get(orderId);
		
		if(order == null) {
			throw new OrderNotFoundException("Order not found iwht id "+orderId);
		}
		
		UserDto user = userClientService.getUserById(order.getUserId());
		
		return new OrderResponseDto(
				order.getOrderId(),
				order.getProductName(),
				order.getAmount(),
				user);
	}
	

}
