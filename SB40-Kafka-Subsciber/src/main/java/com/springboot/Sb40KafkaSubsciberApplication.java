package com.springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.KafkaListener;

import com.springboot.constant.AppConstants;

@SpringBootApplication
public class Sb40KafkaSubsciberApplication {

	public static void main(String[] args) {
		SpringApplication.run(Sb40KafkaSubsciberApplication.class, args);
	}
	
	@KafkaListener(topics = AppConstants.TOPIC, groupId = "group_order")
	public void subscribeMsg(String Order) {
		System.out.println("*** Msg Recieved from Kafka *** :: ");
		System.out.println(Order);
	}
}
