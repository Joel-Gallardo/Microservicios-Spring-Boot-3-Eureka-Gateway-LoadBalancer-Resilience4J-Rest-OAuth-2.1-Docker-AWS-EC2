package com.joel.springcloud.microservices.product_microservice.services;

import java.util.List;
import java.util.Optional;

import com.joel.springcloud.microservices.product_microservice.entities.Product;

public interface ProductService {

    List<Product> findAll();

    Optional<Product> findById(Long id);
}
