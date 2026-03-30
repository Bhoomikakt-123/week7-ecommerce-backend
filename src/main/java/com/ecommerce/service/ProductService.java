package com.ecommerce.service;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.model.entity.Product;
@Service @RequiredArgsConstructor
public class ProductService {
private final ProductRepository repo;
public List<Product> getAll(){ return repo.findAll(); }
public Product save(Product p){ return repo.save(p); }
}