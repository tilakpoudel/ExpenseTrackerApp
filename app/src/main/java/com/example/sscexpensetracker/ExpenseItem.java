package com.example.sscexpensetracker;

/**
 * ExpenseItem represents the data model for RecyclerView items (Unit 6 & 7).
 */
public class ExpenseItem {
    private long id;
    private String title;
    private String amount;
    private String category;
    private String date;

    public ExpenseItem(String title, String amount, String category, String date) {
        this.id = 0;
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public ExpenseItem(long id, String title, String amount, String category, String date) {
        this.id = id;
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
    public String getAmount() { return amount; }
    public String getCategory() { return category; }
    public String getDate() { return date; }
}
