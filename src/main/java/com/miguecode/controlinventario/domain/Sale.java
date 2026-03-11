package com.miguecode.controlinventario.domain;

import java.util.ArrayList;
import java.util.List;

public class Sale {
    private static int lastId = 1;
    private int id;
    private List<SaleDetail>  saleDetails;
    private double total;
    public Sale() {
        this.id = lastId++;
        this.saleDetails = new ArrayList<SaleDetail>();
    }

    public List<SaleDetail> getSaleDetails() {
        return saleDetails;
    }

    public double getTotal() {
        return total;
    }

    private SaleDetail getSaleDetailByProductId(int productId) {
        for (SaleDetail saleDetail : saleDetails) {
            if (saleDetail.checkProduct(productId)) {
                return saleDetail;
            }
        }

        return null;
    }

    private void calculateTotal() {
        this.total = 0;
        for  (SaleDetail saleDetail : saleDetails) {
            this.total+=saleDetail.calculateTotal();
        }
    }

    public void addSaleDetail(Product product, int quantity) {
        SaleDetail saleDetail = getSaleDetailByProductId(product.getId());

        if (saleDetail == null) {
            saleDetail = new SaleDetail(this,  product, quantity);
            saleDetails.add(saleDetail);
        } else {
            saleDetail.addQuantity(quantity);
        }
        product.restQuantity(quantity);
        this.calculateTotal();
    }

    public boolean checkId(int id) {
        return this.id == id;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Numero de factura: "+this.id+"\nTotal: "+this.total;
    }

    public String toStringShort() {
        return String.format("%-10s %-10.2f", this.id, this.total);
    }
}
