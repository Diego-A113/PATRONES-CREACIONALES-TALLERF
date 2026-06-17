package com.example.factory;

import com.example.model.*;

public class ConcreteProductFactory implements ProductFactory {

    @Override
    public Product createProduct(String type) {

        if (type.equalsIgnoreCase("physical")) {
            return new ProductoFisico(
                    "Laptop",
                    1200.0,
                    2.5,
                    "35x25x2 cm"
            );
        }

        else if (type.equalsIgnoreCase("digital")) {
            return new ProductoDigital(
                    "Ebook",
                    20.0,
                    15.5,
                    "PDF"
            );
        }

        throw new IllegalArgumentException("Invalid product type");
    }
}
