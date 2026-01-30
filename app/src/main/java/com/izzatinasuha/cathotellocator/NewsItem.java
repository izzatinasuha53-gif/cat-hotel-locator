package com.izzatinasuha.cathotellocator;

public class NewsItem {
    private String id;
    private String title;
    private String content;
    private String category;
    private String imageUrl;
    private String date;

    public NewsItem(String id, String title, String content, String category, String imageUrl, String date) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.category = category;
        this.imageUrl = imageUrl;
        this.date = date;
    }

    // Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getCategory() { return category; }
    public String getImageUrl() { return imageUrl; }
    public String getDate() { return date; }
}