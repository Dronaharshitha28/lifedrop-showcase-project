package com.lifedrop.model;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class OrderStore {
    private static final OrderStore instance = new OrderStore();
    private final List<Order> orders = new CopyOnWriteArrayList<>();
    private final List<Runnable> listeners = new CopyOnWriteArrayList<>();
    private String currentAddress = "Sector 7, Block B, Medical Hub Tower, Drone Hub #4";
    private int orderCounter = 101;

    private OrderStore() {
        // Pre-populate demo initial order
        addOrder(new Order("LD-1001", "Paracetamol 500mg & Dolo 650", "Emergency Med Kit", 7.70, 
            Order.OrderType.MEDICINE, Order.DeliveryMode.OVERHEAD_ROPE_POD, currentAddress, "ROPE-POD-04", 3));
    }

    public static OrderStore getInstance() {
        return instance;
    }

    public List<Order> getOrders() {
        return new ArrayList<>(orders);
    }

    public void addOrder(Order order) {
        orders.add(0, order);
        notifyListeners();
    }

    public String createOrderId() {
        return "LD-" + (orderCounter++);
    }

    public String getCurrentAddress() { return currentAddress; }
    public void setCurrentAddress(String address) {
        this.currentAddress = address;
        notifyListeners();
    }

    public void addChangeListener(Runnable listener) {
        listeners.add(listener);
    }

    private void notifyListeners() {
        for (Runnable r : listeners) {
            try { r.run(); } catch (Exception ignored) {}
        }
    }
}
