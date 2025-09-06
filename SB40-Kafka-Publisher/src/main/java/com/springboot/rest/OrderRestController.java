package com.springboot.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.binding.Order;
import com.springboot.service.OrderService;

@RestController
public class OrderRestController {
	
	@Autowired
	public OrderService service;
	
	@PostMapping("/order")
	public String placeOrder(@RequestBody Order order) 
	{
		return service.publishMsg(order);
	}
}
