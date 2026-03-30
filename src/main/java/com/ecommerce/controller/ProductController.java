package com.ecommerce.controller;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.List;
import com.ecommerce.service.ProductService;
import com.ecommerce.model.entity.Product;
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
private final ProductService service;
@GetMapping public List<Product> get(){ return service.getAll(); }
@PostMapping public Product add(@RequestBody Product p){ return service.save(p); }
}