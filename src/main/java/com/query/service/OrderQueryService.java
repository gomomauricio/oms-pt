package com.query.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.query.model.OrderView;
import com.query.repository.OrderViewRepository;

@Service
public class OrderQueryService {
	
	
	private final OrderViewRepository repository;
	
	

    public OrderQueryService(OrderViewRepository repository) {
		super();
		this.repository = repository;
	}



	public List<OrderView> findAll(){
        return repository.findAll();
    }

}
