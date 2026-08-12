package com.command.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.command.model.CreateOrderRequest;
import com.command.model.Order;
import com.command.repository.OrderRepository;
import com.kafka.producer.KafkaProducer;

@Service
public class OrderCommandService {
	
	 private final OrderRepository repository;
	    private final KafkaProducer producer;
	    
	    

	    public OrderCommandService(OrderRepository repository, KafkaProducer producer) {
			super();
			this.repository = repository;
			this.producer = producer;
		}



		public String create(CreateOrderRequest request){

	        Order order = new Order();

	        order.setCustomer(request.customer());
	        order.setTotal(request.total());

	        repository.save(order);

	        producer.sendOrderCreated(order);

	        return order.getId();
	    }
		
		public Order byId(String id)
		{
			 Order  op = repository.findById(id)  
					                       .orElseThrow( () -> 
					                                         new RuntimeException( "Order not found: " + id) );
			 
			 return op;
		}
	    
	    
}
