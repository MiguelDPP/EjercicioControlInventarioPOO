package com.miguecode.controlinventario.controller;

import com.miguecode.controlinventario.domain.Sale;
import com.miguecode.controlinventario.service.InventoryService;
import com.miguecode.controlinventario.service.SaleService;
import com.miguecode.controlinventario.ui.ProductPrinter;
import com.miguecode.controlinventario.util.Console;
import com.miguecode.controlinventario.util.Validator;

public class SaleController {
    private SaleService saleService = SaleService.getInstance();
    private InventoryService inventoryService = InventoryService.getInstance();

    public void sellProduct() {
        System.out.println("---- Vender Productos ----");
        String key = "";

        if (!inventoryService.hasInventory()) {
            System.out.println("No hay inventario disponible");
            return;
        }

        int saleId = this.saleService.createSale();
        do {
            ProductPrinter.printProduct(this.inventoryService.getProducts());
            int productId = Console.readValidator("Ingrese el ID del producto que desea vender: ", Integer::parseInt, Validator::positiveNumber);
            int productQuantity = Console.readValidator("Ingrese la cantidad a añadir: ", Integer::parseInt, Validator::positiveNumber);

            try {
                this.saleService.addProductToSale(saleId, productId, productQuantity);
                System.out.println("---- Producto agregado exitosamente ----");
            } catch (RuntimeException e) {
                Console.printException(e);
            }
            this.resumeSale(saleId);
            key = Console.read("Si desea agregar otro producto presione la teclas [S], de lo contrario presione cualquier tecla: ", String::toString);
        }  while (key.equalsIgnoreCase("s"));

        this.saleService.checkSale(saleId);
    }

    public void resumeSale(int saleId) {
        Sale sale = this.saleService.getSaleById(saleId);
        if (sale == null) {
            System.out.println("Venta no encontrada");
        }else {
            ProductPrinter.printSaleResume(sale);
        }
    }

    public void cancelSale() {
        System.out.println("---- Registrar una devolución ----");
        ProductPrinter.printShortSales(this.saleService.getSales());
        int saleId = Console.readValidator("Ingresa el id de la venta que se desea eliminar: ", Integer::parseInt, Validator::positiveNumber);

        try {
            this.saleService.removeSale(saleId);
            System.out.println("---- Venta eliminada exitosamente ----");
        } catch (RuntimeException e) {
            Console.printException(e);
        }
    }

    public void showSales() {
        ProductPrinter.printSales(this.saleService.getSales());
    }

}
