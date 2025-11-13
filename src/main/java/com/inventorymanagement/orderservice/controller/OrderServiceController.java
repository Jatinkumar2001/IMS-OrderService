package com.inventorymanagement.orderservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventorymanagement.orderservice.dto.CustomerDTO;
import com.inventorymanagement.orderservice.dto.OrderDto;
import com.inventorymanagement.orderservice.service.CustomerService;
import com.inventorymanagement.orderservice.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderServiceController {
	
	@Autowired
	CustomerService customerService;
	
	@Autowired
	OrderService orderService;
	
	
	@GetMapping("/fetchAll")
	public ResponseEntity<List<OrderDto>> getAllOrders(){
		List<OrderDto> orderList = orderService.getAllOrders();
		return ResponseEntity.status(HttpStatus.OK).body(orderList);		
	}
	
	@GetMapping("/customer/fetchAll")
	public ResponseEntity<List<CustomerDTO>> getAllCustomers(){
		List<CustomerDTO> customerDTO = customerService.getAllCustomers();
		return ResponseEntity.status(HttpStatus.OK).body(customerDTO);
	}

}
