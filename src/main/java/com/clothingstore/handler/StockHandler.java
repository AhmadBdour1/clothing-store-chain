package com.clothingstore.handler;

import com.clothingstore.model.Order;

/**
 * Handler 1 — Stock Validation
 * Checks if the requested quantity is available in stock.
 * Rejects the order immediately if not enough stock exists.
 */
public class StockHandler extends OrderHandler {

    @Override
    public void handle(Order order) {
        System.out.println("\n📦 [StockHandler] Checking stock for: "
                + order.getItem().getName() + " x" + order.getQuantity());

        int available = order.getItem().getStockQuantity();
        int requested = order.getQuantity();

        if (available < requested) {
            System.out.printf("❌ [StockHandler] REJECTED — Only %d units available, requested %d.%n",
                    available, requested);
            order.setStatus("REJECTED - OUT OF STOCK");
            return;  // stop the chain
        }

        // Reserve stock
        order.getItem().setStockQuantity(available - requested);
        System.out.printf("✔ [StockHandler] Stock OK — %d units reserved. Remaining: %d%n",
                requested, order.getItem().getStockQuantity());

        passToNext(order);
    }
}
