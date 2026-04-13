package com.example.session07_it210_bai5.model;

public class Food {
    private String foodName;
    private String category;
    private String imageUrl;
    private double price;

    public Food() {
    }

    public Food(String foodName, String category, String imageUrl, double price) {
        this.foodName = foodName;
        this.category = category;
        this.imageUrl = imageUrl;
        this.price = price;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}