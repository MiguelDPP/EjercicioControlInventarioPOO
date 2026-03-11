package com.miguecode.controlinventario.service;

import com.miguecode.controlinventario.domain.Product;
import com.miguecode.controlinventario.domain.Sale;
import com.miguecode.controlinventario.domain.SaleDetail;
import com.miguecode.controlinventario.exception.EntityNotFoundException;
import com.miguecode.controlinventario.exception.InsufficientStockException;

import java.util.ArrayList;
import java.util.List;

public class SaleService {
    private static final SaleService INSTANCE = new SaleService();
    public static SaleService getInstance() {
        return INSTANCE;
    }
    private List<Sale> sales;
    private InventoryService inventoryService = InventoryService.getInstance();

    private SaleService() {
        this.sales = new ArrayList<>();
    }

    public int createSale() {
        Sale sale = new Sale();
        this.sales.add(sale);
        return sale.getId();
    }

    public Sale getSaleById(int saleId) {
        for (Sale sale : this.sales) {
            if (sale.checkId(saleId)) {
                return sale;
            }
        }

        return null;
    }

    public void addProductToSale(int saleId, int productId, int productQuantity) {
        Sale sale = getSaleById(saleId);
        if (sale == null) {
            throw new EntityNotFoundException("Orden de venta no encontrada");
        }
        Product product = inventoryService.getProductById(productId);
        if (product == null) {
            throw new EntityNotFoundException("Producto con el id "+productId+" no encontrado");
        }

        if (!product.hasQuantity(productQuantity)) {
            throw new InsufficientStockException("El producto seleccionado no cuenta con la cantidad ingresada");
        }

        sale.addSaleDetail(product, productQuantity);
    }

    public List<Sale> getSales() {
        return this.sales;
    }

    private void removeSale(Sale sale) {
        this.sales.remove(sale);
    }

    public void removeSale(int saleId) {
        Sale  sale = getSaleById(saleId);
        if (sale == null) {
            throw new EntityNotFoundException("Orden de venta no encontrada");
        }

        for (SaleDetail saleDetail : sale.getSaleDetails()) {
            saleDetail.getProduct().sumQuantity(saleDetail.getQuantity());
        }

        this.removeSale(sale);
    }

    public void checkSale(int saleId) {
        Sale sale = getSaleById(saleId);
        if (sale != null && sale.getSaleDetails().isEmpty()) {
            this.removeSale(sale);
        }
    }

}
