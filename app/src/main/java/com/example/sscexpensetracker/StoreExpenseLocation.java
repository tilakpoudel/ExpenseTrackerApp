package com.example.sscexpensetracker;

/**
 * StoreExpenseLocation represents geotagged store locations and expense details (Unit 7 / Lab 10).
 */
public class StoreExpenseLocation {
    private String storeName;
    private double amount;
    private String category;
    private double latitude;
    private double longitude;
    private String date;

    public StoreExpenseLocation(String storeName, double amount, String category, double latitude, double longitude, String date) {
        this.storeName = storeName;
        this.amount = amount;
        this.category = category;
        this.latitude = latitude;
        this.longitude = longitude;
        this.date = date;
    }

    public String getStoreName() { return storeName; }
    public double getAmount() { return amount; }
    public String getCategory() { return category; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public String getDate() { return date; }
}
