package com.ffucks.controller;

import com.ffucks.model.Product;
import com.ffucks.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public void create(@RequestBody Product product) throws IOException {
        service.save(product);
    }

    @GetMapping("/{id}")
    public Product get(@PathVariable String id) throws IOException {
        return service.findById(id);
    }

    @GetMapping("/search")
    public List<Product> search(@RequestParam String q) throws IOException {
        return service.search(q);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) throws IOException {
        service.delete(id);
    }
}
