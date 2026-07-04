package com.example.dingcan.model;

import java.io.Serializable;

public class Product implements Serializable {
    private String name;
    private double price;
    private int monthlySales;
    private String rating;
    private String ingredients;
    private int imageResId;

    public Product(String name, double price, int monthlySales, String rating,
                   String ingredients, int imageResId) {
        this.name = name;
        this.price = price;
        this.monthlySales = monthlySales;
        this.rating = rating;
        this.ingredients = ingredients;
        this.imageResId = imageResId;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getMonthlySales() { return monthlySales; }
    public String getRating() { return rating; }
    public String getIngredients() { return ingredients; }
    public int getImageResId() { return imageResId; }
}
