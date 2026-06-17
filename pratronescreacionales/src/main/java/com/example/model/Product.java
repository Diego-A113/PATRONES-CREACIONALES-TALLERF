package com.example.model;

public abstract class Product {
    protected String nombre;
    protected double precio;

    public Product(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public abstract void showInfo();
}
