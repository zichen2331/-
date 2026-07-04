package com.example.dingcan;

import com.example.dingcan.model.Address;
import com.example.dingcan.model.Order;

import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private static UserManager instance;
    private String username = "";
    private String password = "";
    private boolean isLoggedIn = false;
    private List<Order> orders = new ArrayList<>();
    private List<Address> addresses = new ArrayList<>();

    private UserManager() {
        addresses.add(new Address("张三", "13800138000", "北京市朝阳区建国路88号", true));
    }

    public static UserManager getInstance() {
        if (instance == null) {
            instance = new UserManager();
        }
        return instance;
    }

    public boolean login(String username, String password) {
        if (this.username.isEmpty()) {
            this.username = username;
            this.password = password;
            this.isLoggedIn = true;
            return true;
        }
        if (this.username.equals(username) && this.password.equals(password)) {
            this.isLoggedIn = true;
            return true;
        }
        return false;
    }

    public void logout() {
        this.isLoggedIn = false;
    }

    public boolean isLoggedIn() { return isLoggedIn; }
    public String getUsername() { return username; }

    public void addOrder(Order order) {
        orders.add(0, order);
    }

    public List<Order> getOrders() { return orders; }

    public List<Address> getAddresses() { return addresses; }

    public void addAddress(Address address) {
        if (address.isDefault()) {
            for (Address addr : addresses) {
                addr.setDefault(false);
            }
        }
        addresses.add(address);
    }

    public void updateAddress(int index, Address address) {
        if (address.isDefault()) {
            for (Address addr : addresses) {
                addr.setDefault(false);
            }
        }
        addresses.set(index, address);
    }

    public void removeAddress(int index) {
        addresses.remove(index);
    }

    public Address getDefaultAddress() {
        for (Address addr : addresses) {
            if (addr.isDefault()) return addr;
        }
        return addresses.isEmpty() ? null : addresses.get(0);
    }
}
