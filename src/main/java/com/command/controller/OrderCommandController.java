package com.command.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.command.model.CreateOrderRequest;
import com.command.service.OrderCommandService;

@RestController
@RequestMapping("/api/orders")
public class OrderCommandController {
	
	 private final OrderCommandService service;
	 
	 

	    public OrderCommandController(OrderCommandService service) {
		super();
		this.service = service;
	}



		@PostMapping
	    public String create(
	            @RequestBody CreateOrderRequest request){
System.out.println("  -->> Entra a crear orden");
	        return service.create(request);
	    }

}
