package com.springboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.springboot.binding.Order;
import com.springboot.constant.AppConstants;

@Service
public class OrderService {
	
	@Autowired
	private KafkaTemplate<String, Order> kafkaTemplate;
	
	public String publishMsg(Order order) {
		
		kafkaTemplate.send(AppConstants.TOPIC, order);
		return "Msg published to kafka topic";
	}
}
