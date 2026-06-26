package com.command.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.command.model.CreateOrderRequest;
import com.command.repository.OrderRepository;
import com.kafka.producer.KafkaProducer;

@ExtendWith(MockitoExtension.class)
public class OrderCommandServiceTest {

	@Mock
	private OrderRepository repo;
	
	@Mock
	private KafkaProducer producer;
	
	@InjectMocks
	private OrderCommandService service;
	
	@Test 
	void shouldCreateOrder()
	{
		CreateOrderRequest req = new CreateOrderRequest("MGM", 500.0);
		
		service.create(req);
		
		verify( repo ).save( any() );
		
		verify( producer ).sendOrderCreated( any() );
		
	}
	
	
	
	
}
