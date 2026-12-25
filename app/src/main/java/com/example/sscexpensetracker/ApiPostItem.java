package com.example.sscexpensetracker;

/**
 * ApiPostItem represents a remote resource item from JSONPlaceholder API (Unit 7).
 */
public class ApiPostItem {
    private int id;
    private String title;
    private String body;

    public ApiPostItem(int id, String title, String body) {
        this.id = id;
        this.title = title;
        this.body = body;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getBody() { return body; }
}
