package com.miguecode.controlinventario.ui;

import com.miguecode.controlinventario.domain.Product;
import com.miguecode.controlinventario.domain.Sale;
import com.miguecode.controlinventario.domain.SaleDetail;

import java.util.List;

public class ProductPrinter {
    public static void printProduct(List<Product> products) {
        System.out.printf("%-24sCatalogo De Productos\n","");
        System.out.println("-----------------------------------------------------------------------");
        System.out.printf("%-10s %-30s %-10s %-10s\n", "Id", "Nombre", "Cantidad", "Precio");
        System.out.println("-----------------------------------------------------------------------");
        for (Product product : products) {
            System.out.println(product);
        };
        System.out.println("-----------------------------------------------------------------------");
    }

    public static void printSaleResume(Sale sale) {
        System.out.printf("%-24sResumen de venta\n","");
        System.out.println("-----------------------------------------------------------------------");
        System.out.println(sale);
        System.out.println("-----------------------------------------------------------------------");
        System.out.printf("%-24sDetalle de venta\n","");
        System.out.println("-----------------------------------------------------------------------");
        System.out.printf("%-10s %-30s %-10s %-10s %-10s\n", "Id", "Nombre", "Precio", "Cantidad", "Subtotal");
        System.out.println("-----------------------------------------------------------------------");
        for (SaleDetail saleDetail : sale.getSaleDetails()) {
            System.out.println(saleDetail);
        }
        System.out.println("-----------------------------------------------------------------------");
        System.out.printf("%-60s %10.2f\n","Total" ,sale.getTotal());
        System.out.println("-----------------------------------------------------------------------");
    }

    public static void printSales(List<Sale> sales) {
        System.out.printf("%-24sRegistro de ventas\n","");
        System.out.println("-----------------------------------------------------------------------");
        if (sales.isEmpty()) {
            System.out.println("No hay registros de ventas");
        }
        for (Sale sale : sales) {
            printSaleResume(sale);
            System.out.println("\n");
        }
    }

    public static void printShortSales(List<Sale> sales) {
        System.out.printf("%-24sRegistro de ventas\n","");
        System.out.println("-----------------------------------------------------------------------");
        if (sales.isEmpty()) {
            System.out.println("No hay registros de ventas");
        }
        System.out.printf("%-10s %-10s\n", "Id", "Total");
        System.out.println("-----------------------------------------------------------------------");
        for (Sale sale : sales) {
            System.out.println(sale.toStringShort());
        }
        System.out.println("-----------------------------------------------------------------------");
    }
}
