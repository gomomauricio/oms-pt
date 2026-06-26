package com.query.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.times;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.query.model.OrderView;
import com.query.repository.OrderViewRepository;

@ExtendWith(MockitoExtension.class)
public class OrderQueryServiceTest {
	
	@Mock
	private OrderViewRepository repo;// Simula el repositorio

    @InjectMocks
    private OrderQueryService orderQueryService; // Inyecta automáticamente los mocks aquí
    
    
	
	
	@Test 
	void findAll_ShouldReturnListOfOrderViews()
	{
		OrderView order1 = new OrderView(); // Asume que tienes un constructor o setters
        OrderView order2 = new OrderView();
        List<OrderView> expectedOrders = List.of(order1, order2); // Uso de List.of (inmutable y limpio)
		
     // Definimos el comportamiento del Mock
        when(repo.findAll()).thenReturn(expectedOrders);
        
     // 2. Act (Ejecutar la acción a probar)
        List<OrderView> actualOrders = orderQueryService.findAll();
        
     // 3. Assert (Verificar los resultados)
        assertNotNull(actualOrders, "La lista no debería ser nula");
        assertEquals(2, actualOrders.size(), "La lista debería contener 2 elementos");
        assertEquals(expectedOrders, actualOrders, "La lista devuelta debe ser idéntica a la esperada");

        // Verificación extra: Asegurarnos de que el repositorio realmente fue llamado exactamente 1 vez
        verify(repo, times(1)).findAll();
		 
	}

}
