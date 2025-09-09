package com.jhon.springcloud.msvc.items.clients;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.jhon.springcloud.msvc.items.models.Product;

@FeignClient(url = "localhost:8080", name = "products")
public interface ProductFeignClient {

    @GetMapping
    List<Product> findAll();

    @GetMapping("/{id}")
    Product detailsProduct(@PathVariable Long id);

    
} 