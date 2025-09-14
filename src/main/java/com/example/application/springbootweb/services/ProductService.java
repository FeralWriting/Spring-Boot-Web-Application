package com.example.application.springbootweb.services;

import com.example.application.springbootweb.domain.Product;

public interface ProductService {

    Iterable<Product> listAllProducts();

    Product getProductById(Integer id);

    Product saveProduct(Product product);

    public void deleteProduct(Integer id);
}
