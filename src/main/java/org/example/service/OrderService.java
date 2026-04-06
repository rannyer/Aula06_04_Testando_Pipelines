package org.example.service;

import org.example.model.Order;
import org.example.model.Product;

public class OrderService {
    public boolean orderIsValid(Order order){
        if (order == null){
            return false;
        }
        if (order.getClientName() == null || order.getClientName().isEmpty()) {
            return false;
        }
        if (order.getProducts() == null || order.getProducts().isEmpty()) {
            return false;
        }
        if (order.getDiscount() < 0) {
            return false;
        }
        for(Product product : order.getProducts()){
            if (product.getName() == null || product.getName().isEmpty()) {
                return false;
            }
            if (product.getQuantity() <= 0) {
                return false;
            }
            if (product.getPrice() < 0) {
                return false;
            }
        }
        double total = calulateTotalWithDiscount(order);
        if (total <= 0) {
            return false;
        }

        return true;
    }

    public double calculateTotal(Order order){
        double total = 0;
        for(Product product : order.getProducts()){
            total += product.getPrice() * product.getQuantity();
        }
        total = total - (total * (order.getDiscount() / 100));
        return total;
    }
    public double calcularFrete(Order order){
        double total = calculateTotal(order);

        if(total > 1000){
            return 0;
        }
        return total * 0.1;
    }

    public double calulateTotalWithDiscount(Order order){
        double total =  calculateTotal(order);

        if(order.getDiscount() < 0){
            throw new IllegalArgumentException("Discount cannot be negative");
        }
        if(order.getDiscount() > total){
            throw new IllegalArgumentException("Discount cannot be negative");
        }
        return total - order.getDiscount();
    }


}
