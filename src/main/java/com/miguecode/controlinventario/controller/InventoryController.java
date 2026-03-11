package com.miguecode.controlinventario.controller;

import com.miguecode.controlinventario.domain.Product;
import com.miguecode.controlinventario.exception.DuplicateEntityException;
import com.miguecode.controlinventario.exception.EntityNotFoundException;
import com.miguecode.controlinventario.service.InventoryService;
import com.miguecode.controlinventario.ui.ProductPrinter;
import com.miguecode.controlinventario.util.Console;
import com.miguecode.controlinventario.util.Validator;

public class InventoryController {
    private final InventoryService inventoryService =  InventoryService.getInstance();
    public void addProduct() {
        System.out.println("---- Agregar Producto Al Inventario ----");
        String productName = Console.readValidator("Ingrese el nombre del producto: ", String::toString, Validator::isNotEmpty);
        double productPrice = Console.readValidator("Ingrese el precio del producto: ", Double::parseDouble, Validator::positiveNumber);
        int productQuantity = Console.readValidator("Ingrese la cantidad disponible del producto: ", Integer::parseInt, Validator::positiveNumber);

        try {
            this.inventoryService.addProduct(productName, productPrice, productQuantity);
            System.out.println("---- Producto agregado correctamente ----");
        } catch (DuplicateEntityException e) {
            Console.printException(e);
        }
    }
    public void updateQuantityByProduct() {
        System.out.println("---- Actualizar Cantidad de inventario ----");
        this.showInventory();
        int productId = Console.readValidator("Ingrese el Id del producto que desea actualizar: ", Integer::parseInt, Validator::positiveNumber);
        int productQuantity = Console.readValidator("Ingrese la cantidad a actualizar: ", Integer::parseInt, Validator::positiveNumber);

        try {
            this.inventoryService.updateProductQuantity(productId, productQuantity);
            System.out.println("---- Producto actualizado correctamente ----");
        } catch (EntityNotFoundException e) {
            Console.printException(e);
        }
    }

    public void showInventory() {
        ProductPrinter.printProduct(this.inventoryService.getProducts());
    }

    public void calculateTotalPrice() {
        System.out.println("---- Precio Total del Inventario ----");
        System.out.println("El precio total de todos los productos del inventario es de $"+this.inventoryService.calculateTotalPrice());
    }


}
