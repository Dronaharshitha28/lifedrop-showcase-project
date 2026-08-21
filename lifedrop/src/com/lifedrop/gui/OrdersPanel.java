package com.lifedrop.gui;

import com.lifedrop.model.Order;
import com.lifedrop.model.OrderStore;
import java.awt.*;
import java.util.List;
import javax.swing.*;

public class OrdersPanel extends JPanel {
    private final JPanel ordersListContainer = new JPanel();

    public OrdersPanel() {
        setBackground(Theme.BG_DARK);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("📦 PLACED ORDERS & LIVE TUNNEL TRACKING");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.GREEN_SUCCESS);

        JLabel subtitle = new JLabel("Live real-time status of all active medicine, food, and emergency dispatches.");
        subtitle.setFont(Theme.FONT_BODY);
        subtitle.setForeground(Theme.TEXT_MUTED);

        header.add(title, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);
        add(header, BorderLayout.NORTH);

        // List Scroll Container
        ordersListContainer.setLayout(new BoxLayout(ordersListContainer, BoxLayout.Y_AXIS));
        ordersListContainer.setOpaque(false);

        JScrollPane scrollPane = new JScrollPane(ordersListContainer);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);

        // Register store listener for auto refresh
        OrderStore.getInstance().addChangeListener(this::refreshOrders);

        // Initial render
        refreshOrders();
    }

    private void refreshOrders() {
        ordersListContainer.removeAll();
        List<Order> orders = OrderStore.getInstance().getOrders();

        if (orders.isEmpty()) {
            JLabel emptyLabel = new JLabel("No active orders placed yet. Select items from MEDICINE or FOOD tab!");
            emptyLabel.setFont(Theme.FONT_HEADER);
            emptyLabel.setForeground(Theme.TEXT_MUTED);
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            ordersListContainer.add(Box.createRigidArea(new Dimension(0, 40)));
            ordersListContainer.add(emptyLabel);
        } else {
            for (Order order : orders) {
                ordersListContainer.add(createOrderCard(order));
                ordersListContainer.add(Box.createRigidArea(new Dimension(0, 10)));
            }
        }

        ordersListContainer.revalidate();
        ordersListContainer.repaint();
    }

    private JPanel createOrderCard(Order order) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(Theme.BG_PANEL_ALT);
        card.setMaximumSize(new Dimension(1200, 110));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(getBorderColorForType(order.getType()), 1),
            BorderFactory.createEmptyBorder(12, 15, 12, 15)
        ));

        // Left Info
        JPanel left = new JPanel(new GridLayout(3, 1, 2, 2));
        left.setOpaque(false);

        JLabel idLabel = new JLabel(order.getOrderId() + "  |  " + order.getItemName());
        idLabel.setFont(Theme.FONT_HEADER);
        idLabel.setForeground(Color.WHITE);

        JLabel catLabel = new JLabel("Category: " + order.getCategoryOrRestaurant() + "  |  Delivery System: " + formatMode(order.getDeliveryMode()) + " (" + order.getVehicleId() + ")");
        catLabel.setFont(Theme.FONT_BODY);
        catLabel.setForeground(Theme.TEXT_MUTED);

        JLabel locLabel = new JLabel("📍 Delivery Location: " + order.getDeliveryAddress());
        locLabel.setFont(Theme.FONT_SMALL);
        locLabel.setForeground(Theme.CYAN_ACCENT);

        left.add(idLabel);
        left.add(catLabel);
        left.add(locLabel);

        // Right Price & Status Badge
        JPanel right = new JPanel(new GridLayout(2, 1, 4, 4));
        right.setOpaque(false);

        JLabel priceLabel = new JLabel(order.getTotalPrice() > 0 ? String.format("$%.2f", order.getTotalPrice()) : "FREE (EMERGENCY SOS)");
        priceLabel.setFont(Theme.FONT_TITLE);
        priceLabel.setForeground(order.getTotalPrice() > 0 ? Theme.GREEN_SUCCESS : Theme.RED_EMERGENCY);
        priceLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        JLabel statusBadge = new JLabel(" 🚀 " + order.getStatus() + " (" + order.getEstimatedMinutes() + " mins) ");
        statusBadge.setFont(Theme.FONT_BOLD);
        statusBadge.setForeground(Color.BLACK);
        statusBadge.setOpaque(true);
        statusBadge.setBackground(order.getType() == Order.OrderType.EMERGENCY_SOS ? Theme.RED_EMERGENCY : Theme.CYAN_ACCENT);
        statusBadge.setHorizontalAlignment(SwingConstants.RIGHT);

        right.add(priceLabel);
        right.add(statusBadge);

        card.add(left, BorderLayout.CENTER);
        card.add(right, BorderLayout.EAST);

        return card;
    }

    private Color getBorderColorForType(Order.OrderType type) {
        switch (type) {
            case EMERGENCY_SOS: return Theme.RED_EMERGENCY;
            case FOOD: return Theme.ORANGE_FOOD;
            default: return Theme.CYAN_ACCENT;
        }
    }

    private String formatMode(Order.DeliveryMode mode) {
        switch (mode) {
            case OVERHEAD_ROPE_POD: return "Overhead Cable Rope Pod 🚠";
            case AI_FOOD_POD: return "AI Autonomous Vehicle 🚙";
            case EMERGENCY_AMBULANCE: return "Dedicated Ambulance Corridor 🚑";
            default: return "Express Transit";
        }
    }
}
