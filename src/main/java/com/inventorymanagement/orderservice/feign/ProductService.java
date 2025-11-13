package com.inventorymanagement.orderservice.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.inventorymanagement.orderservice.dto.ProductDto;

@FeignClient("Product-Service")
public interface ProductService {

    @PostMapping("/api/products/add")
    public ResponseEntity<Void> addProduct(@RequestBody ProductDto reqBody) ;

    @GetMapping("/api/products/{id}")
    public ResponseEntity<ProductDto> getProduct(@PathVariable String id);

    @GetMapping("/api/products/delete/{id}")
    public ResponseEntity<Void> addProduct(@PathVariable String id);


    @GetMapping("/api/products/fetchAll")
    public ResponseEntity<List<ProductDto>> getProductList();
    
    @PostMapping("/api/products/fetchAll")
    public ResponseEntity<List<ProductDto>> getProductList(@RequestBody List<Long> ids);

}
