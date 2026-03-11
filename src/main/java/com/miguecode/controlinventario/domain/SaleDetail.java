package com.miguecode.controlinventario.domain;

public class SaleDetail {
    private static int lastId = 1;
    private int id;
    private Product product;
    private int quantity;
    private Sale sale;

    public SaleDetail(Sale sale, Product product, int quantity) {
        this.sale = sale;
        this.product = product;
        this.quantity = quantity;
    }

    public boolean checkProduct(int productId) {
        return this.product.checkId(productId);
    }

    public void addQuantity(int quantity) {
        this.quantity += quantity;
    }

    public double calculateTotal() {
        return product.getPrice()*quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return String.format("%-10s %-30s $%-9.2f %-10s $%-10.2f", this.product.getId(), this.product.getName(), this.product.getPrice(), this.quantity, this.calculateTotal());
    }
}
