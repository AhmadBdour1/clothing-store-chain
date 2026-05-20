package com.clothingstore.model;

public class Order {
    private String orderId;
    private ClothingItem item;
    private Customer customer;
    private int quantity;
    private PaymentMethod paymentMethod;
    private String deliveryLocation;
    private String couponCode;
    private double finalPrice;
    private String status;

    public Order(String orderId, ClothingItem item, Customer customer,
                 int quantity, PaymentMethod paymentMethod,
                 String deliveryLocation, String couponCode) {
        this.orderId    = orderId;
        this.item       = item;
        this.customer   = customer;
        this.quantity   = quantity;
        this.paymentMethod = paymentMethod;
        this.deliveryLocation = deliveryLocation;
        this.couponCode = couponCode;
        this.finalPrice = item.getPrice() * quantity;
        this.status     = "PENDING";
    }

    // Getters & Setters
    public String getOrderId()               { return orderId; }
    public ClothingItem getItem()            { return item; }
    public Customer getCustomer()            { return customer; }
    public int getQuantity()                 { return quantity; }
    public PaymentMethod getPaymentMethod()  { return paymentMethod; }
    public String getDeliveryLocation()      { return deliveryLocation; }
    public String getCouponCode()            { return couponCode; }
    public double getFinalPrice()            { return finalPrice; }
    public void setFinalPrice(double price)  { this.finalPrice = price; }
    public String getStatus()                { return status; }
    public void setStatus(String status)     { this.status = status; }

    @Override
    public String toString() {
        return String.format(
            "Order[id=%s | item=%s | qty=%d | customer=%s | price=%.2f JD | status=%s]",
            orderId, item.getName(), quantity, customer.getName(), finalPrice, status
        );
    }
}
