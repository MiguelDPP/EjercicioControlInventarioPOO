package com.miguecode.controlinventario.domain;

public class Product {
    private static int lastId = 1;
    private int id;
    private String name;
    private double price;
    private int quantity;
    public Product(String name, double price, int quantity) {
        this.id = lastId++;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public boolean checkName(String productName) {
        return productName.equalsIgnoreCase(name);
    }

    public boolean checkId(int productId) {
        return productId == id;
    }
    public void setQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        }
    }

    public boolean hasQuantity(int quantity) {
        return this.quantity >= quantity;
    }

    public double getTotalPrice() {
        return this.price * this.quantity;
    }

    public void restQuantity(int quantity) {
        if (quantity >= 0 && quantity <= this.quantity) {
            this.quantity -= quantity;
        }
    }

    public void sumQuantity(int quantity) {
        this.quantity += quantity;
    }

    @Override
    public String toString() {
        return String.format("%-10s %-30s %-10s $%-10.2f", this.id, this.name, this.quantity, this.price);
    }
}
