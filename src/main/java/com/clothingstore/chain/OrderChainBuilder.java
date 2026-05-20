package com.clothingstore.chain;

import com.clothingstore.handler.*;

/**
 * Builds and returns the full Chain of Responsibility.
 *
 * Chain order:
 *   StockHandler → DiscountHandler → PaymentHandler → ShippingHandler
 */
public class OrderChainBuilder {

    public static OrderHandler buildChain() {
        OrderHandler stock    = new StockHandler();
        OrderHandler discount = new DiscountHandler();
        OrderHandler payment  = new PaymentHandler();
        OrderHandler shipping = new ShippingHandler();

        // Link the chain: Stock → Discount → Payment → Shipping
        stock.setNext(discount)
             .setNext(payment)
             .setNext(shipping);

        return stock;  // return the head of the chain
    }
}
