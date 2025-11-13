package com.inventorymanagement.orderservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventorymanagement.orderservice.dto.CustomerDTO;
import com.inventorymanagement.orderservice.dto.OrderDto;
import com.inventorymanagement.orderservice.dto.OrderItemDto;
import com.inventorymanagement.orderservice.dto.ProductDto;
import com.inventorymanagement.orderservice.models.Customer;
import com.inventorymanagement.orderservice.models.Order;
import com.inventorymanagement.orderservice.models.OrderItem;
import com.inventorymanagement.orderservice.repository.CustomerRepository;

@Service
public class CustomerService {

	@Autowired
	CustomerRepository customerRepository;
	
	public List<CustomerDTO> getAllCustomers() {
	    List<Customer> customers = customerRepository.findAll();
	    return customers.stream().map(this::toCustomerDTO).toList();
	}
	
	private CustomerDTO toCustomerDTO(Customer customer) {
	    CustomerDTO dto = new CustomerDTO();
	    dto.setId(customer.getId());
	    dto.setFirstName(customer.getFirstName());
	    dto.setLastName(customer.getLastName());
	    dto.setPosition(customer.getPosition());
	    dto.setMobile(customer.getMobile());

	    List<OrderDto> orderDtos = customer.getOrders().stream()
	        .map(this::toOrderDTO)
	        .toList();

	    dto.setOrders(orderDtos);
	    return dto;
	}

	private OrderDto toOrderDTO(Order order) {
	    OrderDto dto = new OrderDto();
	    dto.setId(order.getId());

	    List<OrderItemDto> items = order.getItems().stream()
	        .map(this::toOrderItemDTO)
	        .toList();

	    dto.setProducts(items);
	    return dto;
	}

	private OrderItemDto toOrderItemDTO(OrderItem item) {
	    OrderItemDto dto = new OrderItemDto();
	    dto.setQuantity(item.getQuantity());

	    // optionally fetch product details from another service or table
	    ProductDto product = new ProductDto();
	    product.setId(item.getProductId());
	    dto.setProductDto(product);

	    return dto;
	}


}
