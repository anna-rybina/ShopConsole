package com.github.annarybina;

public class Product {
    private static long nextId = 1;

    private final long id;
    private final String name;
    private final double price;
    private final String brand;

    public Product(String name, double price, String brand) {
        this.id = nextId++;
        this.name = name;
        this.price = price;
        this.brand = brand;
    }

    // Геттеры (инкапсуляция)
    public long getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getBrand() { return brand; }

    @Override
    public String toString() {
        return id + ". " + name + " - " + price + " руб. (" + brand + ")";
    }
}
