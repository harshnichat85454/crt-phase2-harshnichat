package com.example.demo;


import com.example.demo.Product;
import com.example.demo.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductRepository repo;

    @GetMapping
    public List<Product> getProducts(@RequestParam double price,
                                     @RequestParam String category) {

        return repo.findProducts(price, category);
    }
}