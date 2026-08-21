package com.lifedrop.model;

import java.time.LocalDateTime;

public class Order {
    public enum OrderType { MEDICINE, FOOD, EMERGENCY_SOS }
    public enum DeliveryMode { OVERHEAD_ROPE_POD, AI_FOOD_POD, EMERGENCY_AMBULANCE }

    private String orderId;
    private String itemName;
    private String categoryOrRestaurant;
    private double totalPrice;
    private OrderType type;
    private DeliveryMode deliveryMode;
    private String status;
    private LocalDateTime timestamp;
    private String deliveryAddress;
    private String vehicleId;
    private int estimatedMinutes;

    public Order(String orderId, String itemName, String categoryOrRestaurant, double totalPrice, OrderType type, DeliveryMode deliveryMode, String deliveryAddress, String vehicleId, int estimatedMinutes) {
        this.orderId = orderId;
        this.itemName = itemName;
        this.categoryOrRestaurant = categoryOrRestaurant;
        this.totalPrice = totalPrice;
        this.type = type;
        this.deliveryMode = deliveryMode;
        this.status = "Confirmed & Queued";
        this.timestamp = LocalDateTime.now();
        this.deliveryAddress = deliveryAddress;
        this.vehicleId = vehicleId;
        this.estimatedMinutes = estimatedMinutes;
    }

    public String getOrderId() { return orderId; }
    public String getItemName() { return itemName; }
    public String getCategoryOrRestaurant() { return categoryOrRestaurant; }
    public double getTotalPrice() { return totalPrice; }
    public OrderType getType() { return type; }
    public DeliveryMode getDeliveryMode() { return deliveryMode; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public String getVehicleId() { return vehicleId; }
    public int getEstimatedMinutes() { return estimatedMinutes; }
}
