package com.example.application.springbootweb.repositories;

import com.example.application.springbootweb.domain.Product;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepository extends CrudRepository<Product, Integer> {
}
