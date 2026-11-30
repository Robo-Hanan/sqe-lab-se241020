package com.sqelab.lab05;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private Map<String, double[]> items; // Stores [price, quantity]
    private double discountPercent;

    public ShoppingCart() {
        items = new HashMap<>();
        discountPercent = 0;
    }

    public void addItem(String name, double price, int quantity) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name cannot be empty");
        }
        if (price <= 0 || quantity <= 0) {
            throw new IllegalArgumentException("Price and quantity must be greater than 0");
        }
        if (items.containsKey(name)) {
            double[] existing = items.get(name);
            existing[1] += quantity; // Increases quantity if item exists
        } else {
            items.put(name, new double[]{price, quantity});
        }
    }

    public boolean removeItem(String name) {
        if (items.containsKey(name)) {
            items.remove(name);
            return true;
        }
        return false;
    }

    public int getItemCount() {
        int count = 0;
        for (double[] item : items.values()) {
            count += item[1];
        }
        return count;
    }

    public void applyDiscount(double percent) {
        // DELIBERATE BUG: The requirement says 0 to 50 (both included).
        // This condition incorrectly rejects 50.Also did this in lab class
        if (percent < 0 || percent >= 50) {     //correct one now
            throw new IllegalArgumentException("Discount must be between 0 and 50");
        }
        this.discountPercent = percent;
    }

    public double getDiscountPercent() {
    return discountPercent;
    }

    public double getTotal() {
        double total = 0;
        for (double[] item : items.values()) {
            total += item[0] * item[1];
        }
        double discountAmount = total * (discountPercent / 100.0);
        return total - discountAmount;
    }
}