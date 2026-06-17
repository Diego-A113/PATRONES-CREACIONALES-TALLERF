package com.example;

import com.example.factory.ConcreteProductFactory;
import com.example.factory.ProductFactory;
import com.example.model.Product;
import com.example.singleton.DatabaseConnection;

public class Main {

    public static void main(String[] args) {

        // ---------- Singleton ----------
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();

        db1.connect();

        if (db1 == db2) {
            System.out.println("Singleton works: same instance");
        }

        System.out.println();

        // ---------- Factory ----------
        ProductFactory factory = new ConcreteProductFactory();

        Product p1 = factory.createProduct("physical");
        p1.showInfo();

        System.out.println();

        Product p2 = factory.createProduct("digital");
        p2.showInfo();
    }
}