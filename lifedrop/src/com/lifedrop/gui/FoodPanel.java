package com.lifedrop.gui;

import com.lifedrop.model.FoodItem;
import com.lifedrop.model.Order;
import com.lifedrop.model.OrderStore;
import java.awt.*;
import java.util.*;
import java.util.List;
import javax.swing.*;

public class FoodPanel extends JPanel {
    private final Map<String, List<FoodItem>> restaurantMenus = new LinkedHashMap<>();
    private final JPanel foodCardsContainer = new JPanel();
    private final TunnelCanvasPanel tunnelCanvas;
    private final OrderMachinePanel machinePanel;
    private String selectedRestaurant = "Royal Biryani House";

    public FoodPanel(TunnelCanvasPanel tunnelCanvas, OrderMachinePanel machinePanel) {
        this.tunnelCanvas = tunnelCanvas;
        this.machinePanel = machinePanel;
        setBackground(Theme.BG_DARK);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Initialize restaurants and their food items with prices
        initFoodData();

        // Top Header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("🍕 FOOD DELIVERY SECTION - RESTAURANT HUB");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.ORANGE_FOOD);

        JLabel subtitle = new JLabel("Select a restaurant below to view dishes and prices. Delivered via AI Autonomous Pods!");
        subtitle.setFont(Theme.FONT_BODY);
        subtitle.setForeground(Theme.TEXT_MUTED);

        header.add(title, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);
        add(header, BorderLayout.NORTH);

        // Center split layout: Left restaurant selector list, Right dishes grid
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setOpaque(false);
        splitPane.setBorder(null);
        splitPane.setDividerSize(6);
        splitPane.setDividerLocation(220);

        // Restaurant Selector List (Left Side)
        JPanel restaurantListPanel = new JPanel();
        restaurantListPanel.setLayout(new BoxLayout(restaurantListPanel, BoxLayout.Y_AXIS));
        restaurantListPanel.setOpaque(false);

        JLabel resHeader = new JLabel("SELECT RESTAURANT");
        resHeader.setFont(Theme.FONT_BOLD);
        resHeader.setForeground(Theme.TEXT_MUTED);
        resHeader.setBorder(BorderFactory.createEmptyBorder(0, 5, 10, 5));
        restaurantListPanel.add(resHeader);

        ButtonGroup bg = new ButtonGroup();
        boolean first = true;
        for (String restName : restaurantMenus.keySet()) {
            JToggleButton btn = new JToggleButton(restName);
            btn.setFont(Theme.FONT_SUBTITLE);
            btn.setForeground(Theme.TEXT_MAIN);
            btn.setBackground(Theme.BG_PANEL_ALT);
            btn.setFocusPainted(false);
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setMaximumSize(new Dimension(210, 42));
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER, 1),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
            ));

            if (first) {
                btn.setSelected(true);
                btn.setBackground(Theme.ORANGE_FOOD);
                btn.setForeground(Color.BLACK);
                first = false;
            }

            btn.addActionListener(e -> {
                selectedRestaurant = restName;
                updateFoodDishes();
            });

            bg.add(btn);
            restaurantListPanel.add(btn);
            restaurantListPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        }

        splitPane.setLeftComponent(restaurantListPanel);

        // Dishes Cards Grid Container (Right Side)
        foodCardsContainer.setLayout(new GridLayout(0, 2, 10, 10));
        foodCardsContainer.setOpaque(false);

        JScrollPane scrollPane = new JScrollPane(foodCardsContainer);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        splitPane.setRightComponent(scrollPane);

        add(splitPane, BorderLayout.CENTER);

        // Display initial dishes
        updateFoodDishes();
    }

    private void initFoodData() {
        // Restaurant 1: Royal Biryani House
        List<FoodItem> biryaniItems = new ArrayList<>();
        biryaniItems.add(new FoodItem("F-101", "Royal Biryani House", "Hyderabadi Chicken Biryani", "Biryani", 12.99, "Rich fragrant basmati rice with succulent spiced chicken.", "15 mins", false));
        biryaniItems.add(new FoodItem("F-102", "Royal Biryani House", "Paneer Dum Biryani", "Biryani", 10.99, "Slow-cooked saffron rice with marinated paneer cubes.", "12 mins", true));
        biryaniItems.add(new FoodItem("F-103", "Royal Biryani House", "Mutton Shahi Biryani", "Biryani", 15.50, "Tender lamb cuts layered with caramelised onions & mint.", "18 mins", false));
        biryaniItems.add(new FoodItem("F-104", "Royal Biryani House", "Butter Chicken Curry + Naan", "Main Course", 13.50, "Creamy tomato gravy chicken served with garlic butter naan.", "15 mins", false));
        restaurantMenus.put("Royal Biryani House", biryaniItems);

        // Restaurant 2: Green Leaf Vegan Cafe
        List<FoodItem> veganItems = new ArrayList<>();
        veganItems.add(new FoodItem("F-201", "Green Leaf Vegan Cafe", "Avocado Quinoa Bowl", "Salad", 9.99, "Fresh avocado, red quinoa, cherry tomatoes & tahini drizzle.", "8 mins", true));
        veganItems.add(new FoodItem("F-202", "Green Leaf Vegan Cafe", "Tofu Veggie Wrap", "Wrap", 8.50, "Grilled organic tofu with spinach & peanut hummus.", "10 mins", true));
        veganItems.add(new FoodItem("F-203", "Green Leaf Vegan Cafe", "Green Goddess Smoothie Bowl", "Beverage", 7.00, "Spirulina, banana, mango topped with chia & granola.", "5 mins", true));
        restaurantMenus.put("Green Leaf Vegan Cafe", veganItems);

        // Restaurant 3: Gourmet Pizza Studio
        List<FoodItem> pizzaItems = new ArrayList<>();
        pizzaItems.add(new FoodItem("F-301", "Gourmet Pizza Studio", "Wood-fired Pepperoni Feast", "Pizza", 14.50, "Crispy artisanal crust, spicy pepperoni & smoked mozzarella.", "12 mins", false));
        pizzaItems.add(new FoodItem("F-302", "Gourmet Pizza Studio", "Classic Margherita Supreme", "Pizza", 11.99, "San Marzano tomatoes, fresh basil & extra virgin olive oil.", "10 mins", true));
        pizzaItems.add(new FoodItem("F-303", "Gourmet Pizza Studio", "Truffle Mushroom Pizza", "Gourmet", 16.00, "Wild forest mushrooms, truffle cream & aged parmesan.", "14 mins", true));
        restaurantMenus.put("Gourmet Pizza Studio", pizzaItems);

        // Restaurant 4: Tokyo Sushi & Ramen
        List<FoodItem> sushiItems = new ArrayList<>();
        sushiItems.add(new FoodItem("F-401", "Tokyo Sushi & Ramen", "Dragon Roll Sushi (8pcs)", "Sushi", 14.99, "Eel, cucumber, avocado overlay & tobiko caviar.", "10 mins", false));
        sushiItems.add(new FoodItem("F-402", "Tokyo Sushi & Ramen", "Tonkotsu Pork Ramen", "Ramen", 13.50, "Rich 12-hour pork broth with chashu pork & soft egg.", "12 mins", false));
        sushiItems.add(new FoodItem("F-403", "Tokyo Sushi & Ramen", "Crispy Vegetable Tempura", "Appetizer", 8.00, "Assorted seasonal vegetables served with dashi dipping sauce.", "8 mins", true));
        restaurantMenus.put("Tokyo Sushi & Ramen", sushiItems);

        // Restaurant 5: Urban Burger Lounge
        List<FoodItem> burgerItems = new ArrayList<>();
        burgerItems.add(new FoodItem("F-501", "Urban Burger Lounge", "Double Smash Cheeseburger", "Burger", 11.50, "Two Angus beef smash patties, double cheddar & secret sauce.", "10 mins", false));
        burgerItems.add(new FoodItem("F-502", "Urban Burger Lounge", "Crispy Truffle Fries", "Sides", 5.50, "Hand-cut potato fries tossed in truffle oil & parmesan.", "6 mins", true));
        burgerItems.add(new FoodItem("F-503", "Urban Burger Lounge", "Classic Chocolate Shake", "Beverage", 4.99, "Thick ice cream milkshake with whipped cream & fudge.", "4 mins", true));
        restaurantMenus.put("Urban Burger Lounge", burgerItems);
    }

    private void updateFoodDishes() {
        foodCardsContainer.removeAll();
        List<FoodItem> items = restaurantMenus.getOrDefault(selectedRestaurant, new ArrayList<>());

        for (FoodItem item : items) {
            foodCardsContainer.add(createFoodCard(item));
        }

        foodCardsContainer.revalidate();
        foodCardsContainer.repaint();
    }

    private JPanel createFoodCard(FoodItem food) {
        JPanel card = new JPanel(new BorderLayout(8, 8));
        card.setBackground(Theme.BG_PANEL_ALT);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER, 1),
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));

        // Top line
        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JLabel dishLabel = new JLabel(food.getDishName());
        dishLabel.setFont(Theme.FONT_HEADER);
        dishLabel.setForeground(Color.WHITE);

        JLabel priceLabel = new JLabel(String.format("$%.2f", food.getPrice()));
        priceLabel.setFont(Theme.FONT_TITLE);
        priceLabel.setForeground(Theme.ORANGE_FOOD);

        top.add(dishLabel, BorderLayout.WEST);
        top.add(priceLabel, BorderLayout.EAST);

        // Middle description
        JPanel mid = new JPanel(new GridLayout(2, 1, 2, 2));
        mid.setOpaque(false);

        JLabel restTag = new JLabel("Restaurant: " + food.getRestaurantName() + "  |  Prep Time: " + food.getPrepTime());
        restTag.setFont(Theme.FONT_SMALL);
        restTag.setForeground(Theme.TEXT_MUTED);

        JLabel desc = new JLabel(food.getDescription());
        desc.setFont(Theme.FONT_BODY);
        desc.setForeground(Theme.TEXT_MAIN);

        mid.add(restTag);
        mid.add(desc);

        // Bottom action button
        JPanel bot = new JPanel(new BorderLayout());
        bot.setOpaque(false);

        JLabel typeBadge = new JLabel(food.isVeg() ? " 🟢 VEG " : " 🔴 NON-VEG ");
        typeBadge.setFont(Theme.FONT_SMALL);
        typeBadge.setForeground(food.isVeg() ? Theme.GREEN_SUCCESS : Theme.RED_EMERGENCY);
        bot.add(typeBadge, BorderLayout.WEST);

        JButton orderBtn = new JButton("Dispatch AI Food Pod 🚙");
        orderBtn.setBackground(Theme.ORANGE_FOOD);
        orderBtn.setForeground(Color.BLACK);
        orderBtn.setFont(Theme.FONT_BOLD);
        orderBtn.setFocusPainted(false);
        orderBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        orderBtn.addActionListener(e -> {
            String orderId = OrderStore.getInstance().createOrderId();
            Order newOrder = new Order(orderId, food.getDishName(), food.getRestaurantName(), food.getPrice(),
                Order.OrderType.FOOD, Order.DeliveryMode.AI_FOOD_POD,
                OrderStore.getInstance().getCurrentAddress(), "FOOD-POD-08", 8);

            OrderStore.getInstance().addOrder(newOrder);
            tunnelCanvas.triggerDispatchNotification(food.getDishName(), "AI FOOD POD");
            machinePanel.setLastProcessedItem(food.getDishName() + " (" + food.getRestaurantName() + ") -> Dispatched to Food Pod");

            JOptionPane.showMessageDialog(this,
                "🍕 Food Order Placed!\n\nDish: " + food.getDishName() + "\nRestaurant: " + food.getRestaurantName() +
                "\nTotal: $" + food.getPrice() + "\nDelivery System: AI Autonomous Food Vehicle (Lane 1)\nETA: ~8 Mins\n\nTrack progress in the ORDERS tab!",
                "LifeDrop Food Express", JOptionPane.INFORMATION_MESSAGE);
        });

        bot.add(orderBtn, BorderLayout.EAST);

        card.add(top, BorderLayout.NORTH);
        card.add(mid, BorderLayout.CENTER);
        card.add(bot, BorderLayout.SOUTH);

        return card;
    }
}
