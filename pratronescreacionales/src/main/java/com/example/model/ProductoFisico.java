package com.example.model;

public class ProductoFisico extends Product {
    private double peso;
    private String dimensiones;

    public ProductoFisico(String nombre, double precio, double peso, String dimensiones) {
        super(nombre, precio);
        this.peso = peso;
        this.dimensiones = dimensiones;
    }

    @Override
    public void showInfo() {
        System.out.println("Producto Fisico:");
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Peso: " + peso);
        System.out.println("Dimensiones: " + dimensiones);
    }
}
