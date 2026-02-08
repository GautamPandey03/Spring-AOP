package com.prectice.aop.service;

import com.prectice.aop.entity.Product;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ProductService {
    ResponseEntity<String> saveProduct(Product product);
    // GET - get product by id
    ResponseEntity<Product> getProductById(Long id);

    // GET - get all products
    ResponseEntity<List<Product>> getAllProducts();

    // PUT - update product
    ResponseEntity<String> updateProduct(Long id, Product product);

    // DELETE - delete product
    ResponseEntity<String> deleteProduct(Long id);

}
