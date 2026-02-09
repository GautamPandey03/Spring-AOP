package com.prectice.aop.controller;

import com.prectice.aop.entity.Product;
import com.prectice.aop.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "REST API Crud operation",
        description = "This is for basic operation of HTTP method and swagger integrate"

)
@RestController
@RequestMapping("/product")
public class ProductController {
    private final ProductService productService;

    // Constructor injection (recommended)
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(
            summary = "Add new Product in DB",
            description = "HTTP Put method to add product."
    )
    // POST - create product
    @PostMapping("/addProduct")
    public ResponseEntity<String> saveProduct(@RequestBody Product product) {
        return productService.saveProduct(product);
    }
    @Operation(
            summary = "Fetch Product by specific ID",
            description = "HTTP Get method to get product by ID"
    )

    // GET - get product by id
    @GetMapping("getProduct/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }
    @Operation(
            summary = "Fetch All Products",
            description = "HTTP Get method to get all list of products"
    )
    @GetMapping("/getAll")
    public ResponseEntity<List<Product>> getAllProuduct(){
        return productService.getAllProducts();
    }
}
