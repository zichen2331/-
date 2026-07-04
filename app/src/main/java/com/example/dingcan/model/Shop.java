package com.example.dingcan.model;

import java.io.Serializable;
import java.util.List;

public class Shop implements Serializable {
    private String name;
    private int monthlySales;
    private double minOrderPrice;
    private double deliveryFee;
    private String deliveryTime;
    private String promotion;
    private int imageResId;
    private List<Product> products;

    public Shop(String name, int monthlySales, double minOrderPrice, double deliveryFee,
                String deliveryTime, String promotion, int imageResId, List<Product> products) {
        this.name = name;
        this.monthlySales = monthlySales;
        this.minOrderPrice = minOrderPrice;
        this.deliveryFee = deliveryFee;
        this.deliveryTime = deliveryTime;
        this.promotion = promotion;
        this.imageResId = imageResId;
        this.products = products;
    }

    public String getName() { return name; }
    public int getMonthlySales() { return monthlySales; }
    public double getMinOrderPrice() { return minOrderPrice; }
    public double getDeliveryFee() { return deliveryFee; }
    public String getDeliveryTime() { return deliveryTime; }
    public String getPromotion() { return promotion; }
    public int getImageResId() { return imageResId; }
    public List<Product> getProducts() { return products; }
}
