package com.example.factory;

import com.example.model.Product;

public interface ProductFactory {
    Product createProduct(String type);
}
