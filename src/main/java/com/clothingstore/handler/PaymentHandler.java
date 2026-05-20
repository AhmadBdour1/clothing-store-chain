package com.clothingstore.handler;

import com.clothingstore.model.Order;
import com.clothingstore.model.PaymentMethod;

/**
 * Handler 3 — Payment Processing
 * Handles three payment methods:
 *   - CASH        → always accepted, store notes it for collection
 *   - CREDIT_CARD → always accepted (simulated gateway approval)
 *   - WALLET      → deduct from customer's wallet; reject if insufficient
 */
public class PaymentHandler extends OrderHandler {

    @Override
    public void handle(Order order) {
        double amount = order.getFinalPrice();
        System.out.printf("%n💳 [PaymentHandler] Processing %.2f JD via %s for %s%n",
                amount, order.getPaymentMethod(), order.getCustomer().getName());

        boolean paid = switch (order.getPaymentMethod()) {
            case CASH        -> processCash(order, amount);
            case CREDIT_CARD -> processCreditCard(order, amount);
            case WALLET      -> processWallet(order, amount);
        };

        if (!paid) {
            order.setStatus("REJECTED - PAYMENT FAILED");
            return;  // stop the chain
        }

        System.out.println("✔ [PaymentHandler] Payment successful!");
        passToNext(order);
    }

    private boolean processCash(Order order, double amount) {
        System.out.printf("  💵 Cash order — %.2f JD to be collected on delivery.%n", amount);
        return true;
    }

    private boolean processCreditCard(Order order, double amount) {
        // Simulate gateway approval
        System.out.printf("  💳 Credit card charged: %.2f JD — Gateway: APPROVED%n", amount);
        return true;
    }

    private boolean processWallet(Order order, double amount) {
        double balance = order.getCustomer().getWalletBalance();
        if (balance < amount) {
            System.out.printf("  ❌ Wallet balance insufficient: %.2f JD < %.2f JD%n", balance, amount);
            return false;
        }
        order.getCustomer().setWalletBalance(balance - amount);
        System.out.printf("  👛 Wallet deducted: %.2f JD | Remaining balance: %.2f JD%n",
                amount, order.getCustomer().getWalletBalance());
        return true;
    }
}
