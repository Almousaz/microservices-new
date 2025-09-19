package com.microservices.Ecom.product_service.repository;


import com.microservices.Ecom.product_service.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;



public interface ProductRepository extends MongoRepository<Product, String> {
}
