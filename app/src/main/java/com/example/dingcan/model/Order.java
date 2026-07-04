package com.example.dingcan.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Order implements Serializable {
    private String id;
    private List<CartItem> items;
    private double totalPrice;
    private double deliveryFee;
    private String address;
    private String time;
    private String status;

    public Order(String id, List<CartItem> items, double totalPrice, double deliveryFee, String address, String time) {
        this.id = id;
        this.items = new ArrayList<>(items);
        this.totalPrice = totalPrice;
        this.deliveryFee = deliveryFee;
        this.address = address;
        this.time = time;
        this.status = "已完成";
    }

    public String getId() { return id; }
    public List<CartItem> getItems() { return items; }
    public double getTotalPrice() { return totalPrice; }
    public double getDeliveryFee() { return deliveryFee; }
    public String getAddress() { return address; }
    public String getTime() { return time; }
    public String getStatus() { return status; }
}
