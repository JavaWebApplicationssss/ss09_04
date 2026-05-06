package com.example.ss09_04.model;

import java.io.Serializable;

public class SellerRegistrationForm implements Serializable {

    // Step 1: Personal Information
    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    // Step 2: Shop Information
    private String shopName;
    private String shopAddress;
    private String shopDescription;

    // Getters and Setters

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName;
    }

    public String getShopAddress() {
        return shopAddress;
    }

    public void setShopAddress(String shopAddress) {
        this.shopAddress = shopAddress;
    }

    public String getShopDescription() {
        return shopDescription;
    }

    public void setShopDescription(String shopDescription) {
        this.shopDescription = shopDescription;
    }

    @Override
    public String toString() {
        return "SellerRegistrationForm{" +
               "firstName='" + firstName + '\'' +
               ", lastName='" + lastName + '\'' +
               ", email='" + email + '\'' +
               ", phone='" + phone + '\'' +
               ", shopName='" + shopName + '\'' +
               ", shopAddress='" + shopAddress + '\'' +
               ", shopDescription='" + shopDescription + '\'' +
               '}';
    }
}
