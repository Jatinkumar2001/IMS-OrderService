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

@RestController
@RequestMapping("/api/customer")
public class CustomerController {
	
	@Autowired
	CustomerService customerService;
	
	@GetMapping("/fetchAll")
	public ResponseEntity<List<CustomerDTO>> getAllCustomers(){
		List<CustomerDTO> customerDTO = customerService.getAllCustomers();
		return ResponseEntity.status(HttpStatus.OK).body(customerDTO);
	}

}
