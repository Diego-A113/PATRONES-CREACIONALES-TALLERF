package com.example.model;


public class ProductoDigital extends Product {
    private double tamaño;
    private String formato;

    public ProductoDigital(String nombre, double precio, double tamaño, String formato) {
        super(nombre, precio);
        this.tamaño = tamaño;
        this.formato = formato;
    }

    @Override
    public void showInfo() {
        System.out.println("Producto Digital:");
        System.out.println("Nombre: " + nombre);
        System.out.println("Price: " + precio);
        System.out.println("Tamaño: " + tamaño + " MB");
        System.out.println("Formato: " + formato);
    }
}