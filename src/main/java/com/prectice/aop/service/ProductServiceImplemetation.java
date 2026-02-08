package com.prectice.aop.service;

import com.prectice.aop.entity.Product;
import com.prectice.aop.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceImplemetation implements ProductService{
    @Autowired
   public ProductRepository repository;
    @Override
    public ResponseEntity<String> saveProduct(Product product) {
        Product save = repository.save(product);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Product created successfully");
    }

    @Override
    public ResponseEntity<Product> getProductById(Long id) {
        Optional<Product> byId = repository.findById(id);
       // Optional<Optional<Product>> byId1 = Optional.ofNullable(repository.findById(id));
        // 200 OK + Product
        // 404, no body
        return byId.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @Override
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.status(HttpStatus.OK).body(repository.findAll());
    }

    @Override
    public ResponseEntity<String> updateProduct(Long id, Product product) {
        return null;
    }

    @Override
    public ResponseEntity<String> deleteProduct(Long id) {
        return null;
    }
}
