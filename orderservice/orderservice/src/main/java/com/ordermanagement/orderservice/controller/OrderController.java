package com.ordermanagement.orderservice.controller;

import com.ordermanagement.orderservice.dto.OrderRequestDTO;
import com.ordermanagement.orderservice.dto.OrderResponseDTO;
import com.ordermanagement.orderservice.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // Endpoint para crear un pedido, solo usuarios autenticados
    @PostMapping //quiero crear recurso una orden de compra
    @PreAuthorize("hasRole('USER')") // Protege con JWT y rol USER 
    //debe tener role user el jwt en el authorize header no otro tipo de usuario
    
    public ResponseEntity<OrderResponseDTO> createOrder(@RequestBody OrderRequestDTO request) {
        //este metodo devuelve un dto order response con los datos de la orden creada, 
    	//siempre y cuando vengan del front los request los requerimientos monto, producto, etc
    	OrderResponseDTO response = orderService.createOrder(request);
    	//delega la logica en el service para crear la orden a partir del request y la guarda en response
        return ResponseEntity.ok(response);
    }
}
