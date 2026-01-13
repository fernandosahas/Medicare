package model;

import java.io.Serializable;
import java.util.List;

public class Bill implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<String> services;
    private List<Double> charges;
    private double total;

    public Bill(List<String> services, List<Double> charges) {
        this.services = services;
        this.charges = charges;
        calculateTotal();
    }

    public void calculateTotal() {
        total = 0;
        for (Double c : charges) total += c;
    }

    public void processPayment() {
        System.out.println("Payment of $" + total + " processed.");
    }

    public double getTotal() {
        return total;
    }
}
