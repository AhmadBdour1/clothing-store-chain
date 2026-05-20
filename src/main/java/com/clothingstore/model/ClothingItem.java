package com.clothingstore.model;

public class ClothingItem {
    private String id;
    private String name;
    private String category;   // e.g. Shirt, Pants, Jacket
    private String size;
    private double price;
    private int stockQuantity;
    private double weightKg;   // used by ShippingHandler

    public ClothingItem(String id, String name, String category,
                        String size, double price, int stockQuantity, double weightKg) {
        this.id            = id;
        this.name          = name;
        this.category      = category;
        this.size          = size;
        this.price         = price;
        this.stockQuantity = stockQuantity;
        this.weightKg      = weightKg;
    }

    public String   getId()                       { return id; }
    public String   getName()                     { return name; }
    public String   getCategory()                 { return category; }
    public String   getSize()                     { return size; }
    public double   getPrice()                    { return price; }
    public int      getStockQuantity()            { return stockQuantity; }
    public double   getWeightKg()                 { return weightKg; }
    public void     setStockQuantity(int qty)     { this.stockQuantity = qty; }

    @Override
    public String toString() {
        return String.format("%s (%s) - %s | %.2f JD | Stock: %d",
                name, size, category, price, stockQuantity);
    }
}
