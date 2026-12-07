package com.example.sscexpensetracker;

/**
 * ExpenseItem represents the data model for RecyclerView items (Unit 6).
 */
public class ExpenseItem {
    private String title;
    private String amount;
    private String category;
    private String date;

    public ExpenseItem(String title, String amount, String category, String date) {
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public String getTitle() { return title; }
    public String getAmount() { return amount; }
    public String getCategory() { return category; }
    public String getDate() { return date; }
}
