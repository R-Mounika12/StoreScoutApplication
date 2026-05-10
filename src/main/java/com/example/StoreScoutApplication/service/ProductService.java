package com.example.StoreScoutApplication.service;

import com.example.StoreScoutApplication.client.StoreClient;
import com.example.StoreScoutApplication.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final StoreClient storeClient;

    public ProductService(StoreClient storeClient) {
        this.storeClient = storeClient;
    }

    public List<Product>  findAllProducts() {
        return storeClient.findAllProducts();
    }

    public Optional<Product> findProductById(Integer id) {
        try {
            return Optional.ofNullable(storeClient.findById(id));
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public List<Product> findProductByCategory(String category) {
        return storeClient.findByCategory(category);
    }

    public List<String> findAllCategories() {
        return storeClient.findAllCategories();
    }

    public Product saveProduct(Product product) {
        return storeClient.addProduct(product);
    }
}

