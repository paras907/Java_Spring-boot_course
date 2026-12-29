package com.learncodewithdurgesh;

import com.learncodewithdurgesh.model.Product;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class App {
    public static void main(String[] args) {
        System.out.println("Starting apis project..");
//        Product product = new Product("Samsung TV", "qw35254", 50000.9);
//        System.out.println(product);
//        System.out.println("price of the product is "+product.price());

        SpringApplication.run(
                App.class,
                args
        );

    }
}
