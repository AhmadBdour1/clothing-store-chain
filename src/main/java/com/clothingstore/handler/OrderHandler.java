package com.clothingstore.handler;

import com.clothingstore.model.Order;

/**
 * Abstract Handler — defines the chain link interface.
 * Each concrete handler either processes the order or passes it forward.
 */
public abstract class OrderHandler {

    protected OrderHandler nextHandler;

    /**
     * Link this handler to the next one in the chain.
     */
    public OrderHandler setNext(OrderHandler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;   // allows fluent chaining: a.setNext(b).setNext(c)
    }

    /**
     * Try to handle the order. If this handler can't, pass to next.
     */
    public abstract void handle(Order order);

    /**
     * Utility: pass the order to the next handler, or mark complete.
     */
    protected void passToNext(Order order) {
        if (nextHandler != null) {
            nextHandler.handle(order);
        } else {
            System.out.println("✅ [Chain End] Order " + order.getOrderId()
                    + " fully processed! Final: " + order);
        }
    }
}
