package com.microservice_3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
//we use EnableFiegnClients(basepackages = "com.microservices_3) if we dont follow the package structure like controller,service
@EnableFeignClients(basePackages = "com.microservice_3")
public class Microservice3Application {

	public static void main(String[] args) {
		SpringApplication.run(Microservice3Application.class, args);
	}

}
