package com.clothingstore.service;

import com.clothingstore.model.ClothingItem;
import com.clothingstore.model.Customer;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * Manages the store's inventory and customer registry.
 */
public class ClothingStore {

    private final Map<String, ClothingItem> inventory = new HashMap<>();
    private final Map<String, Customer>     customers = new HashMap<>();

    public void addItem(ClothingItem item) {
        inventory.put(item.getId(), item);
    }

    public void addCustomer(Customer customer) {
        customers.put(customer.getId(), customer);
    }

    public ClothingItem getItem(String id) {
        return inventory.get(id);
    }

    public Customer getCustomer(String id) {
        return customers.get(id);
    }

    public void printInventory() {
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║         🛍️  STORE INVENTORY        ║");
        System.out.println("╚══════════════════════════════════╝");
        for (ClothingItem item : inventory.values()) {
            System.out.println("  • " + item);
        }
    }

    public void printCustomers() {
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║          👥 CUSTOMERS              ║");
        System.out.println("╚══════════════════════════════════╝");
        for (Customer c : customers.values()) {
            System.out.println("  • " + c);
        }
    }
}
