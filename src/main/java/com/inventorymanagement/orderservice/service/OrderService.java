package com.inventorymanagement.orderservice.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.inventorymanagement.orderservice.dto.CustomerDTO;
import com.inventorymanagement.orderservice.dto.OrderDto;
import com.inventorymanagement.orderservice.dto.OrderItemDto;
import com.inventorymanagement.orderservice.dto.ProductDto;
import com.inventorymanagement.orderservice.feign.ProductService;
import com.inventorymanagement.orderservice.models.Customer;
import com.inventorymanagement.orderservice.models.Order;
import com.inventorymanagement.orderservice.repository.OrderRepository;
import com.netflix.spectator.impl.Hash64;

@Service
public class OrderService {
	@Autowired
	OrderRepository repo;
	
	
	@Autowired
	ProductService productService;
	
	public List<OrderDto> getAllOrders() {
	    // 1. Fetch orders and map to DTO
	    List<OrderDto> orderDtos = repo.findAll().stream()
	        .map(this::toOrderDto)
	        // 2. remove orders with zero products
	        .filter(oDto -> oDto.getProducts() != null && !oDto.getProducts().isEmpty())
	        .collect(Collectors.toList());

	    // … continue with your existing logic …
	    Set<Long> productIds = orderDtos.stream()
	        .flatMap(oDto -> oDto.getProducts().stream())
	        .map(OrderItemDto::getProductId)
	        .collect(Collectors.toSet());

	    if (productIds.isEmpty()) {
	        return orderDtos;
	    }

	    ResponseEntity<List<ProductDto>> response =
	        productService.getProductList(new ArrayList<>(productIds));
	    if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
	        throw new RuntimeException("Failed to fetch product details");
	    }

	    Map<Long, ProductDto> productDtoMap = response.getBody().stream()
	        .collect(Collectors.toMap(ProductDto::getId, Function.identity()));

	    orderDtos.forEach(oDto ->
	        oDto.getProducts().forEach(item -> {
	            ProductDto pDto = productDtoMap.get(item.getProductId());
	            item.setProductDto(pDto);
	        })
	    );

	    return orderDtos;
	}


	
	public OrderDto toOrderDto(Order order) {
	    Customer customer = order.getCustomer();
	    CustomerDTO customerDto = new CustomerDTO(
	        customer.getId(),
	        customer.getFirstName(),
	        customer.getLastName(),
	        customer.getPosition(),
	        customer.getMobile(),
	        customer.getCreatedAt(),
	        customer.getUpdatedAt()
	    );

	    List<OrderItemDto> itemDtos = order.getItems().stream()
	        .map(item -> new OrderItemDto(
	            item.getId(),
	            item.getProductId(),
	            item.getQuantity(),
	            item.getUnitPrice(),
	            item.getCreatedAt(),
	            item.getUpdatedAt()
	        )).collect(Collectors.toList());

	    return new OrderDto(
	        order.getId(),
	        customerDto,
	        order.getOrderDate(),
	        order.getStatus(),
	        order.getTotalAmount(),
	        order.getCreatedAt(),
	        order.getUpdatedAt(),
	        itemDtos
	    );
	}

}
