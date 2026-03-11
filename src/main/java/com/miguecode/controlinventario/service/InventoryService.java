package com.miguecode.controlinventario.service;

import com.miguecode.controlinventario.domain.Product;
import com.miguecode.controlinventario.exception.DuplicateEntityException;
import com.miguecode.controlinventario.exception.EntityNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class InventoryService {
    private static final InventoryService INSTANCE =  new InventoryService();
    private List<Product> products;

    private InventoryService() {
        this.products = new ArrayList<>();
    }
    public static InventoryService getInstance() {
        return INSTANCE;
    }
    public Product getProductByName(String productName) {
        for (Product product : products) {
            if (product.checkName(productName)) {
                return product;
            }
        }
        return null;
    }

    public double calculateTotalPrice() {
        double totalPrice = 0;
        for (Product product : products) {
            totalPrice+= product.getTotalPrice();
        }
        return totalPrice;
    }

    public Product getProductById(int productId) {
        for (Product product : products) {
            if (product.checkId(productId)) {
                return product;
            }
        }
        return null;
    }
    public void addProduct(String productName, double productPrice, int productQuantity) {
        if (this.getProductByName(productName) != null) {
            throw  new DuplicateEntityException("El producto ya existe");
        }
        Product product = new Product(productName, productPrice, productQuantity);
        this.products.add(product);
    }

    public List<Product> getProducts () {
        return this.products;
    }

    public void updateProductQuantity(int productId, int productQuantity) {
        Product product = this.getProductById(productId);
        if (product == null) {
            throw new EntityNotFoundException("El producto con el id "+productId+" no existe");
        }

        product.setQuantity(productQuantity);
    }

    public boolean hasInventory() {
        return !this.getProducts().isEmpty();
    }
}
