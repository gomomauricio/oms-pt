package com.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.command.model.Order;
import com.mauricio.orderms.events.OrderCreatedEvent;

@Service
public class KafkaProducer {
	
	
	private final KafkaTemplate<String ,OrderCreatedEvent> kafkaTemplate;

	public KafkaProducer(KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate) {
		super();
		this.kafkaTemplate = kafkaTemplate;
	}
	
	
	public void sendOrderCreated(Order order)
	{
		OrderCreatedEvent event = OrderCreatedEvent.newBuilder().
										setOrderId( order.getId() ).
										setCustomer( order.getCustomer()).
										setTotal( order.getTotal() ).
										setStatus("CREATED")
										.build();
		
		kafkaTemplate.send("order-created", (String) event.getOrderId(),event );
										
	}
	
	
	
	

}
