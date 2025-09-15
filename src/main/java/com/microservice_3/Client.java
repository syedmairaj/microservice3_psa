package com.microservice_3;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="MICROSERVICE-1")
public interface Client {
	//getmapping must be same what we have given in the controller
	@GetMapping("/message")
	public String getData();
	

}
