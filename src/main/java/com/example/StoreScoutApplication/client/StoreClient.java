package com.example.StoreScoutApplication.client;

import com.example.StoreScoutApplication.model.Product;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.PostExchange;

import java.util.List;

public interface StoreClient {

    @GetExchange("/products")
    List<Product> findAllProducts();

    @GetExchange("/products/{id}")
    Product findById(@PathVariable("id") Integer id);

    @GetExchange("/products/category/{category}")
    List<Product> findByCategory(@PathVariable("category") String category);

    @GetExchange("/products/categories")
    List<String> findAllCategories();

    @PostExchange("/products")
    Product addProduct(@RequestBody Product product);
}
