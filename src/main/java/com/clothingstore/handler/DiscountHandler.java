package com.clothingstore.handler;

import com.clothingstore.model.CustomerType;
import com.clothingstore.model.Order;

import java.util.HashMap;
import java.util.Map;

/**
 * Handler 2 — Discount Application
 * Applies discount based on:
 *   - Customer type (VIP → 10%, PREMIUM → 20%)
 *   - Valid coupon code (SAVE15 → 15%, SUMMER10 → 10%)
 * Takes the BEST discount (not stacked).
 */
public class DiscountHandler extends OrderHandler {

    private static final Map<String, Double> COUPON_DISCOUNTS = new HashMap<>();

    static {
        COUPON_DISCOUNTS.put("SAVE15",  0.15);
        COUPON_DISCOUNTS.put("SUMMER10", 0.10);
        COUPON_DISCOUNTS.put("VIP25",   0.25);
    }

    @Override
    public void handle(Order order) {
        System.out.println("\n🏷️  [DiscountHandler] Calculating discount for: "
                + order.getCustomer().getName());

        double basePrice       = order.getFinalPrice();
        double customerDiscount = getCustomerDiscount(order.getCustomer().getType());
        double couponDiscount   = getCouponDiscount(order.getCouponCode());
        double bestDiscount     = Math.max(customerDiscount, couponDiscount);

        if (bestDiscount > 0) {
            double discountAmount = basePrice * bestDiscount;
            double newPrice       = basePrice - discountAmount;
            order.setFinalPrice(newPrice);
            System.out.printf("✔ [DiscountHandler] Discount applied: %.0f%% → saved %.2f JD | New price: %.2f JD%n",
                    bestDiscount * 100, discountAmount, newPrice);
        } else {
            System.out.println("✔ [DiscountHandler] No discount applicable. Price unchanged: "
                    + String.format("%.2f JD", basePrice));
        }

        passToNext(order);
    }

    private double getCustomerDiscount(CustomerType type) {
        return switch (type) {
            case VIP     -> 0.10;
            case PREMIUM -> 0.20;
            default      -> 0.0;
        };
    }

    private double getCouponDiscount(String coupon) {
        if (coupon == null || coupon.isBlank()) return 0.0;
        return COUPON_DISCOUNTS.getOrDefault(coupon.toUpperCase(), 0.0);
    }
}
