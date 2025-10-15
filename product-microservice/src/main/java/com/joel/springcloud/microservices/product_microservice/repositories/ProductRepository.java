package com.joel.springcloud.microservices.product_microservice.repositories;

import org.springframework.data.repository.CrudRepository;

import com.joel.springcloud.microservices.product_microservice.entities.Product;

public interface ProductRepository extends CrudRepository<Product, Long>{

}
