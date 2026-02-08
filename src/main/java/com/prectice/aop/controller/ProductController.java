package com.prectice.aop.controller;

import com.prectice.aop.entity.Product;
import com.prectice.aop.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    private final ProductService productService;

    // Constructor injection (recommended)
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // POST - create product
    @PostMapping("/addProduct")
    public ResponseEntity<String> saveProduct(@RequestBody Product product) {
        return productService.saveProduct(product);
    }

    // GET - get product by id
    @GetMapping("getProduct/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }
    @GetMapping("/getAll")
    public ResponseEntity<List<Product>> getAllProuduct(){
        return productService.getAllProducts();
    }
}
