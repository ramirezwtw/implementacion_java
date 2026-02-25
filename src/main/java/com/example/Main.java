package com.example;

public class Main {

    public static void main(String[] args) {

        // 🔹 Producto usando constructor por defecto
        Product product1 = new Product();
        product1.setId("P001");
        product1.setName("Mouse");
        product1.setPrice(25.5);
        product1.setStock(10);

        System.out.println("Product 1:");
        System.out.println("ID: " + product1.getId());
        System.out.println("Name: " + product1.getName());
        System.out.println("Price: " + product1.getPrice());
        System.out.println("Stock: " + product1.getStock());

        System.out.println();

        // 🔹 Producto usando constructor parametrizado
        Product product2 = new Product("P123", "Laptop", 1200.0, 50);

        System.out.println("Product 2:");
        System.out.println(product2); // llama automáticamente a toString()

        System.out.println();

        // 🔹 Prueba de validaciones
        product2.setPrice(-100);  // No debería permitirlo
        product2.setStock(-5);    // No debería permitirlo
    }
}