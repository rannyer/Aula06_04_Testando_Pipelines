package org.example.model;

import java.util.List;

public class Order {
    private String clientName;
    private List<Product> products;
    private double discount;

    public Order(String clientName, List<Product> products, double discount) {
        this.clientName = clientName;
        this.products = products;
        this.discount = discount;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }
}
