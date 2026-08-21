package com.lifedrop.gui;

import com.lifedrop.model.MedicineItem;
import com.lifedrop.model.Order;
import com.lifedrop.model.OrderStore;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class MedicinePanel extends JPanel {
    private final List<MedicineItem> medicineList = new ArrayList<>();
    private final TunnelCanvasPanel tunnelCanvas;
    private final OrderMachinePanel machinePanel;

    public MedicinePanel(TunnelCanvasPanel tunnelCanvas, OrderMachinePanel machinePanel) {
        this.tunnelCanvas = tunnelCanvas;
        this.machinePanel = machinePanel;
        setBackground(Theme.BG_DARK);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Load 15-20 essential medicines including Paracetamol, Dolo 650
        initMedicineCatalog();

        // Top Header bar
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("💊 EMERGENCY & ESSENTIAL MEDICINES CATALOG");
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.CYAN_ACCENT);

        JLabel subtitle = new JLabel("Fast 24/7 Delivery via Overhead Cable Rope System (Delivered in < 5 mins)");
        subtitle.setFont(Theme.FONT_BODY);
        subtitle.setForeground(Theme.TEXT_MUTED);

        header.add(title, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);
        add(header, BorderLayout.NORTH);

        // Grid Scroll Pane
        JPanel gridPanel = new JPanel(new GridLayout(0, 2, 12, 12));
        gridPanel.setOpaque(false);

        for (MedicineItem item : medicineList) {
            gridPanel.add(createMedicineCard(item));
        }

        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void initMedicineCatalog() {
        medicineList.add(new MedicineItem("MED-01", "Paracetamol 500mg", "Analgesic / Fever", 3.50, "1 Tablet every 6 hours", "Relieves mild to moderate pain and reduces fever fast.", false));
        medicineList.add(new MedicineItem("MED-02", "Dolo 650mg", "Antipyretic / High Fever", 4.20, "1 Tablet post meal", "High strength fever relief and body pain management.", false));
        medicineList.add(new MedicineItem("MED-03", "Crocin 650", "Pain & Fever", 3.80, "1 Tablet as needed", "Fast acting relief for acute fever and headaches.", false));
        medicineList.add(new MedicineItem("MED-04", "Azithromycin 500mg", "Antibiotic", 8.50, "1 Tablet daily for 3 days", "Broad spectrum antibiotic for respiratory tract infections.", true));
        medicineList.add(new MedicineItem("MED-05", "Amoxicillin 500mg", "Antibiotic", 7.20, "1 Capsule twice daily", "Effective treatment for bacterial throat and sinus infections.", true));
        medicineList.add(new MedicineItem("MED-06", "Cetirizine 10mg", "Antihistamine / Allergy", 2.50, "1 Tablet at bedtime", "Relieves seasonal allergies, running nose, and sneezing.", false));
        medicineList.add(new MedicineItem("MED-07", "Ibuprofen 400mg", "NSAID / Anti-Inflammatory", 3.90, "1 Tablet with food", "Reduces swelling, muscle aches, toothache, and joint pain.", false));
        medicineList.add(new MedicineItem("MED-08", "Pantocid 40mg", "Antacid / Gastro", 5.00, "1 Tablet before breakfast", "Fast relief from severe acidity, heartburn, and GERD.", false));
        medicineList.add(new MedicineItem("MED-09", "Montair LC", "Asthma / Allergy Relief", 6.80, "1 Tablet at night", "Combination therapy for allergic rhinitis and breathlessness.", true));
        medicineList.add(new MedicineItem("MED-10", "Allegra 120mg", "Non-Drowsy Allergy", 6.20, "1 Tablet daily", "24-hour relief from skin hives and allergy symptoms.", false));
        medicineList.add(new MedicineItem("MED-11", "Augmentin 625mg", "Strong Antibiotic", 9.50, "1 Tablet twice daily", "Potent amoxicillin + clavulanate for resistant bacterial bugs.", true));
        medicineList.add(new MedicineItem("MED-12", "Benadryl Cough Syrup", "Cough Relief (100ml)", 4.50, "10ml thrice daily", "Relieves dry cough and throat irritation.", false));
        medicineList.add(new MedicineItem("MED-13", "Volini Pain Relief Gel", "Topical Analgesic", 5.50, "Apply to affected joint", "Instant deep heat relief for back pain and sprains.", false));
        medicineList.add(new MedicineItem("MED-14", "Gelusil Antacid Liquid", "Digestive Care (200ml)", 3.00, "2 Tsps after meals", "Neutralizes stomach acid and gas discomfort immediately.", false));
        medicineList.add(new MedicineItem("MED-15", "Disprin 325mg", "Effervescent Headache", 2.00, "Dissolve 1 in water", "Fast-absorbing headache and migraine pain buster.", false));
        medicineList.add(new MedicineItem("MED-16", "Vitamin C 500mg Chewable", "Immunity Booster", 4.00, "1 Chewable daily", "Essential antioxidant for immune defense & vitality.", false));
        medicineList.add(new MedicineItem("MED-17", "First Aid Emergency Kit", "Emergency Supplies", 15.00, "Complete bandages & gauze", "Sterile bandages, antiseptic wipes, scissors & medical tape.", false));
        medicineList.add(new MedicineItem("MED-18", "Digital Infrared Thermometer", "Diagnostic Tool", 12.50, "Non-contact forehead scan", "Accurate 1-second body temperature reading.", false));
    }

    private JPanel createMedicineCard(MedicineItem med) {
        JPanel card = new JPanel(new BorderLayout(8, 8));
        card.setBackground(Theme.BG_PANEL_ALT);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER, 1),
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));

        // Top info
        JPanel topInfo = new JPanel(new BorderLayout());
        topInfo.setOpaque(false);

        JLabel nameLabel = new JLabel(med.getName());
        nameLabel.setFont(Theme.FONT_HEADER);
        nameLabel.setForeground(Color.WHITE);

        JLabel priceLabel = new JLabel(String.format("$%.2f", med.getPrice()));
        priceLabel.setFont(Theme.FONT_TITLE);
        priceLabel.setForeground(Theme.CYAN_ACCENT);

        topInfo.add(nameLabel, BorderLayout.WEST);
        topInfo.add(priceLabel, BorderLayout.EAST);

        // Center Details
        JPanel centerInfo = new JPanel(new GridLayout(2, 1, 2, 2));
        centerInfo.setOpaque(false);

        JLabel catLabel = new JLabel("Category: " + med.getCategory() + "  |  Dosage: " + med.getDosage());
        catLabel.setFont(Theme.FONT_SMALL);
        catLabel.setForeground(Theme.TEXT_MUTED);

        JLabel descLabel = new JLabel(med.getDescription());
        descLabel.setFont(Theme.FONT_BODY);
        descLabel.setForeground(Theme.TEXT_MAIN);

        centerInfo.add(catLabel);
        centerInfo.add(descLabel);

        // Bottom Action Bar
        JPanel bottomBar = new JPanel(new BorderLayout());
        bottomBar.setOpaque(false);

        if (med.isRequiresPrescription()) {
            JLabel rxTag = new JLabel(" ⚠️ Rx Required ");
            rxTag.setFont(Theme.FONT_SMALL);
            rxTag.setForeground(Theme.YELLOW_WARN);
            bottomBar.add(rxTag, BorderLayout.WEST);
        } else {
            JLabel otcTag = new JLabel(" ✅ Over-the-Counter ");
            otcTag.setFont(Theme.FONT_SMALL);
            otcTag.setForeground(Theme.GREEN_SUCCESS);
            bottomBar.add(otcTag, BorderLayout.WEST);
        }

        JButton orderBtn = new JButton("Dispatch Overhead Pod 🚠");
        orderBtn.setBackground(Theme.CYAN_ACCENT);
        orderBtn.setForeground(Color.BLACK);
        orderBtn.setFont(Theme.FONT_BOLD);
        orderBtn.setFocusPainted(false);
        orderBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        orderBtn.addActionListener(e -> {
            String orderId = OrderStore.getInstance().createOrderId();
            Order newOrder = new Order(orderId, med.getName(), med.getCategory(), med.getPrice(),
                Order.OrderType.MEDICINE, Order.DeliveryMode.OVERHEAD_ROPE_POD,
                OrderStore.getInstance().getCurrentAddress(), "ROPE-POD-" + (10 + (int)(Math.random()*80)), 4);

            OrderStore.getInstance().addOrder(newOrder);
            tunnelCanvas.triggerDispatchNotification(med.getName(), "OVERHEAD ROPE POD");
            machinePanel.setLastProcessedItem(med.getName() + " -> Dispatched to Overhead Rope Pod");

            JOptionPane.showMessageDialog(this,
                "🚀 Order Placed Successfully!\n\nItem: " + med.getName() + "\nPrice: $" + med.getPrice() +
                "\nDelivery System: Overhead Rope Cable Pod\nETA: ~4 Minutes\n\nTrack progress in the ORDERS tab or view moving pod in tunnel!",
                "LifeDrop Medicine Dispatch", JOptionPane.INFORMATION_MESSAGE);
        });

        bottomBar.add(orderBtn, BorderLayout.EAST);

        card.add(topInfo, BorderLayout.NORTH);
        card.add(centerInfo, BorderLayout.CENTER);
        card.add(bottomBar, BorderLayout.SOUTH);

        return card;
    }
}
