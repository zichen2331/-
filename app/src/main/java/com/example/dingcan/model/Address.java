package com.example.dingcan.model;

import java.io.Serializable;

public class Address implements Serializable {
    private String name;
    private String phone;
    private String detail;
    private boolean isDefault;

    public Address(String name, String phone, String detail, boolean isDefault) {
        this.name = name;
        this.phone = phone;
        this.detail = detail;
        this.isDefault = isDefault;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getDetail() { return detail; }
    public void setDetail(String detail) { this.detail = detail; }
    public boolean isDefault() { return isDefault; }
    public void setDefault(boolean isDefault) { this.isDefault = isDefault; }
}
