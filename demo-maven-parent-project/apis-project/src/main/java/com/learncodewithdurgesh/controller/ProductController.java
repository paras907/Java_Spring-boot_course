package com.learncodewithdurgesh.controller;

import com.learncodewithdurgesh.model.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @GetMapping
    public List<Product> getProducts() {
        System.out.println("calling get apis");
        return List.of(new Product("Iphone 17", "2352352", 90000.0));
    }
}
