package com.clothingstore.handler;

import com.clothingstore.model.Order;

/**
 * Handler 4 — Shipping Assignment
 * Determines shipping method based on:
 *   - Location: LOCAL (Amman) / DOMESTIC (Jordan) / INTERNATIONAL
 *   - Weight of the clothing item × quantity
 *
 * Shipping options:
 *   LOCAL       → Same-day delivery (free)
 *   DOMESTIC    → 1-3 business days (2 JD for <2 kg, 5 JD otherwise)
 *   INTERNATIONAL → 7-14 days (15 JD flat + 3 JD/kg)
 */
public class ShippingHandler extends OrderHandler {

    @Override
    public void handle(Order order) {
        String location  = order.getDeliveryLocation().toUpperCase();
        double totalWeight = order.getItem().getWeightKg() * order.getQuantity();

        System.out.printf("%n🚚 [ShippingHandler] Arranging shipping → Location: %s | Weight: %.2f kg%n",
                location, totalWeight);

        double shippingCost;
        String method;
        String eta;

        if (location.equals("LOCAL") || location.equals("AMMAN")) {
            method       = "Same-Day Delivery";
            shippingCost = 0.0;
            eta          = "Today";
        } else if (location.equals("DOMESTIC") || location.equals("JORDAN")) {
            method       = "Standard Domestic Courier";
            shippingCost = totalWeight < 2.0 ? 2.0 : 5.0;
            eta          = "1–3 Business Days";
        } else {
            method       = "International Express";
            shippingCost = 15.0 + (3.0 * totalWeight);
            eta          = "7–14 Business Days";
        }

        double finalWithShipping = order.getFinalPrice() + shippingCost;
        order.setFinalPrice(finalWithShipping);
        order.setStatus("CONFIRMED");

        System.out.printf("✔ [ShippingHandler] Method: %s | ETA: %s | Shipping fee: %.2f JD%n",
                method, eta, shippingCost);
        System.out.printf("  📦 Total including shipping: %.2f JD%n", finalWithShipping);

        passToNext(order);
    }
}
