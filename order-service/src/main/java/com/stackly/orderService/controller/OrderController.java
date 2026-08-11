package com.stackly.orderService.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stackly.orderService.dto.OrderResponseDto;
import com.stackly.orderService.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
	
	private final OrderService orderService;
	
	@GetMapping("/{orderId}")
	public OrderResponseDto getOrder(@PathVariable Long orderId) {
		return orderService.getOrderDetails(orderId);
	}

}
