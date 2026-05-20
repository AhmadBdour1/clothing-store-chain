package com.clothingstore.model;

public class Customer {
    private String id;
    private String name;
    private CustomerType type;   // REGULAR, VIP, PREMIUM
    private double walletBalance;

    public Customer(String id, String name, CustomerType type, double walletBalance) {
        this.id            = id;
        this.name          = name;
        this.type          = type;
        this.walletBalance = walletBalance;
    }

    public String       getId()                          { return id; }
    public String       getName()                        { return name; }
    public CustomerType getType()                        { return type; }
    public double       getWalletBalance()               { return walletBalance; }
    public void         setWalletBalance(double balance) { this.walletBalance = balance; }

    @Override
    public String toString() {
        return String.format("Customer[%s | %s | Wallet: %.2f JD]", name, type, walletBalance);
    }
}
