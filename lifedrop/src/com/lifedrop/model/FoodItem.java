package com.lifedrop.model;

public class FoodItem {
    private String id;
    private String restaurantName;
    private String dishName;
    private String category;
    private double price;
    private String description;
    private String prepTime;
    private boolean isVeg;

    public FoodItem(String id, String restaurantName, String dishName, String category, double price, String description, String prepTime, boolean isVeg) {
        this.id = id;
        this.restaurantName = restaurantName;
        this.dishName = dishName;
        this.category = category;
        this.price = price;
        this.description = description;
        this.prepTime = prepTime;
        this.isVeg = isVeg;
    }

    public String getId() { return id; }
    public String getRestaurantName() { return restaurantName; }
    public String getDishName() { return dishName; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public String getDescription() { return description; }
    public String getPrepTime() { return prepTime; }
    public boolean isVeg() { return isVeg; }
}
