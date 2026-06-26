package com.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.mauricio.orderms.events.OrderCreatedEvent;
import com.query.model.OrderView;
import com.query.repository.OrderViewRepository;

@Component
public class OrderCreatedConsumer {
	
	private final OrderViewRepository repository;
	
	
	
	public OrderCreatedConsumer(OrderViewRepository repository) {
		super();
		this.repository = repository;
	}



	@KafkaListener( topics = "order-created" )
	public void consume(OrderCreatedEvent event)
	{
		OrderView view = new OrderView();
		
		view.setId( event.getOrderId().toString() );
		view.setCustomer( event.getCustomer().toString() );
		view.setTotal( event.getTotal() );
		view.setStatus( event.getStatus().toString() );
		 
		repository.save( view );
	}

}
