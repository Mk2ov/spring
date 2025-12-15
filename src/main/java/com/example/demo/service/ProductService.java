package com.example.demo.service;

import com.example.demo.model.Product;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ProductService {

    private final Map<Long, Product> storage = new HashMap<>();
    private Long currentId = 1L;

    public Product create(Product product) {
        product.setId(currentId++);
        storage.put(product.getId(), product);
        return product;
    }

    public List<Product> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Product findById(Long id) {
        return storage.get(id);
    }

    public Product update(Long id, Product product) {
        product.setId(id);
        storage.put(id, product);
        return product;
    }

    public void delete(Long id) {
        storage.remove(id);
    }
}
