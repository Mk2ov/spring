package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/objects")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // POST /objects
    @PostMapping
    public Product create(@RequestBody Product product) {
        return productService.create(product);
    }

    // GET /objects///////
    @GetMapping
    public List<Product> getAll() {
        return productService.findAll();
    }

    // GET /objects/{id}
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return productService.findById(id);
    }

    // PUT /objects/{id}
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id,
                          @RequestBody Product product) {
        return productService.update(id, product);
    }

    // DELETE /objects/{id}
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }
}
