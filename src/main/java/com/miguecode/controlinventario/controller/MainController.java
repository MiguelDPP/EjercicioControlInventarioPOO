package com.miguecode.controlinventario.controller;

import com.miguecode.controlinventario.service.InventoryService;
import com.miguecode.controlinventario.ui.MenuView;
import com.miguecode.controlinventario.util.Console;
import com.miguecode.controlinventario.util.Validator;

public class MainController {
    private InventoryController inventoryController;
    private SaleController saleController;

    public MainController(InventoryController inventoryController, SaleController saleController) {
        this.inventoryController = inventoryController;
        this.saleController = saleController;
    }

    public void run() {
        short op = 0;

        System.out.println("---- Bienvenido a su Gestor de Inventario WINVS (World Inventory Solution) ----");
        do {
            MenuView.showInitialMenu();
            op = Console.readValidator("Seleccione una opción: ", Short::parseShort, Validator::positiveNumber);

            switch (op) {
                case 1:
                    this.inventoryController.addProduct();
                    break;
                case 2:
                    this.inventoryController.updateQuantityByProduct();
                    break;
                case 3:
                    this.inventoryController.showInventory();
                    break;
                case 4:
                    this.inventoryController.calculateTotalPrice();
                    break;
                case 5:
                    this.saleController.sellProduct();
                    break;
                case 6:
                    this.saleController.showSales();
                    break;
                case 7:
                    this.saleController.cancelSale();
                    break;
                case 8:
                    System.out.println("--- Ha salido del sistema ---");
                    break;
                default:
                    System.out.println("--- Opción incorrecta ---");
            }
        } while (op != 8);
    }
}
