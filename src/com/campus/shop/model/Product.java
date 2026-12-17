package com.campus.shop.model;

public class Product {
   private final String code;
   private String name;
   private double price;
   private int stock;
   private String category;

   private static int totalProducts = 0;
   private final int id;

    public static final double VAT = 0.07;
    public static final int LOW_STOCK = 5;
    public static final int MAX_STOCK = 500;

    public Product(String code, String name, double price, int stock, String category) {
        this.code = code;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
        totalProducts++;
        this.id = totalProducts;
    }

    public Product(String code, String name, double price) {
        this(code, name, price, 0, "General");
    }

    public String getCode() {
        return code;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public int getStock() {
        return stock;
    }
    public String getCategory() {
        return category;
    }
    public int getId() {
        return id;
    }

    public void setPrice(double price) {
        if (PriceChecker.isValidPrice(price)) {
            this.price = price;
        }
        // a bad value: do nothing, the old price stays
    }
    public void setName(String Name) {
        if(!Name.equals(" ")){
            this.name = Name;
        }
    }

    public void printInfo() {
        System.out.println(code + " " + name + " - " + price + " THB (stock: " + stock + ")");
    }

    double totalValue() {
        return price * stock;
    }

    double priceWithVat() {
        return price * (1 + VAT);
    }

    boolean isLowStock() {
        return stock < LOW_STOCK;
    }

    void restock(int amount) {
        if (amount <= 0) return;
        stock = stock + amount;
        if (stock > MAX_STOCK) stock = MAX_STOCK;
    }

    public static int getTotalProducts() {
        return totalProducts;
    }

    public static Product cheaper(Product a, Product b) {
        if (b.price < a.price) return b;
        return a;
    }
}
