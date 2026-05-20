package com.clothingstore.main;

import com.clothingstore.chain.OrderChainBuilder;
import com.clothingstore.handler.OrderHandler;
import com.clothingstore.model.*;
import com.clothingstore.service.ClothingStore;

/**
 * =====================================================
 *   Clothing Store — Chain of Responsibility Pattern
 *   Author : Ahmad Bdour (Adapted)
 *   Pattern: Chain of Responsibility (GoF Behavioral)
 * =====================================================
 *
 *  Chain: StockHandler → DiscountHandler → PaymentHandler → ShippingHandler
 *
 *  5 Scenarios:
 *   1. Regular customer, cash, local → full chain, no discount
 *   2. VIP customer, wallet (enough), domestic → VIP discount applied
 *   3. PREMIUM + coupon, credit card, international → coupon wins
 *   4. Out-of-stock → rejected at StockHandler
 *   5. Wallet insufficient → rejected at PaymentHandler
 */
public class Main {

    public static void main(String[] args) {

        // ── Setup Store ──────────────────────────────────────────────
        ClothingStore store = new ClothingStore();

        // Inventory
        store.addItem(new ClothingItem("SH01", "Classic White Shirt", "Shirt",  "M",  25.0, 10, 0.3));
        store.addItem(new ClothingItem("JK01", "Winter Leather Jacket","Jacket", "L",  89.9,  2, 1.2));
        store.addItem(new ClothingItem("PT01", "Slim Fit Pants",       "Pants",  "32", 45.0,  5, 0.5));
        store.addItem(new ClothingItem("DR01", "Summer Dress",         "Dress",  "S",  55.0,  0, 0.4)); // OUT OF STOCK

        // Customers
        store.addCustomer(new Customer("C001", "Omar Haddad",   CustomerType.REGULAR, 200.0));
        store.addCustomer(new Customer("C002", "Sara Nasser",   CustomerType.VIP,      80.0));
        store.addCustomer(new Customer("C003", "Khalid Mansour", CustomerType.PREMIUM,  15.0));
        store.addCustomer(new Customer("C004", "Lina Barakat",  CustomerType.REGULAR, 300.0));

        store.printInventory();
        store.printCustomers();

        // Build the chain once — reused for all orders
        OrderHandler chain = OrderChainBuilder.buildChain();

        // ── Scenario 1: Regular customer, CASH, LOCAL ────────────────
        printScenarioHeader(1, "Regular customer | Cash | Local delivery | No coupon");
        Order order1 = new Order("ORD-001",
                store.getItem("SH01"),
                store.getCustomer("C001"),
                2, PaymentMethod.CASH, "Amman", null);
        chain.handle(order1);

        // ── Scenario 2: VIP customer, WALLET (enough), DOMESTIC ─────
        printScenarioHeader(2, "VIP customer | Wallet payment | Domestic | No coupon");
        Order order2 = new Order("ORD-002",
                store.getItem("PT01"),
                store.getCustomer("C002"),
                1, PaymentMethod.WALLET, "Jordan", null);
        chain.handle(order2);

        // ── Scenario 3: PREMIUM + coupon VIP25, CREDIT CARD, INTERNATIONAL ──
        printScenarioHeader(3, "PREMIUM customer | Coupon VIP25 (25%) > customer 20% | Credit Card | International");
        Order order3 = new Order("ORD-003",
                store.getItem("JK01"),
                store.getCustomer("C003"),
                1, PaymentMethod.CREDIT_CARD, "UAE", "VIP25");
        chain.handle(order3);

        // ── Scenario 4: OUT OF STOCK ─────────────────────────────────
        printScenarioHeader(4, "Out-of-stock item — should be rejected at StockHandler");
        Order order4 = new Order("ORD-004",
                store.getItem("DR01"),
                store.getCustomer("C004"),
                1, PaymentMethod.CASH, "Amman", null);
        chain.handle(order4);

        // ── Scenario 5: WALLET INSUFFICIENT ──────────────────────────
        printScenarioHeader(5, "Wallet balance 15 JD < order total — rejected at PaymentHandler");
        Order order5 = new Order("ORD-005",
                store.getItem("SH01"),
                store.getCustomer("C003"),   // wallet = 15 JD
                3, PaymentMethod.WALLET, "Jordan", null);   // 3 x 25 = 75 JD
        chain.handle(order5);

        // ── Final Summary ─────────────────────────────────────────────
        System.out.println("\n\n══════════════════════════════════════════");
        System.out.println("            📋 ORDER SUMMARY");
        System.out.println("══════════════════════════════════════════");
        for (Order o : new Order[]{order1, order2, order3, order4, order5}) {
            System.out.printf("  %s → STATUS: %s%n", o.getOrderId(), o.getStatus());
        }
        System.out.println("══════════════════════════════════════════\n");
    }

    private static void printScenarioHeader(int num, String description) {
        System.out.println("\n\n══════════════════════════════════════════════════════");
        System.out.printf("  📌 SCENARIO %d: %s%n", num, description);
        System.out.println("══════════════════════════════════════════════════════");
    }
}
