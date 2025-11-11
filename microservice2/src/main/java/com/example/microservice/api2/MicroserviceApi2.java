package com.example.microservice.api2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class MicroserviceApi2 {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviceApi2.class, args);
	}

}
