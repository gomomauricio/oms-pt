package com.query.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.query.model.OrderView;
import com.query.service.OrderQueryService;

@RestController
@RequestMapping("/api/orders/query")
public class OrderQueryController {
	
	private final OrderQueryService service;
	
	

    public OrderQueryController(OrderQueryService service) {
		super();
		this.service = service;
	}



	@GetMapping
    public List<OrderView> getAll(){

        return service.findAll();
    }

}
