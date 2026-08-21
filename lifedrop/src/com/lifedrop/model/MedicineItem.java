package com.lifedrop.model;

public class MedicineItem {
    private String id;
    private String name;
    private String category;
    private double price;
    private String dosage;
    private String description;
    private boolean requiresPrescription;

    public MedicineItem(String id, String name, String category, double price, String dosage, String description, boolean requiresPrescription) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.dosage = dosage;
        this.description = description;
        this.requiresPrescription = requiresPrescription;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public String getDosage() { return dosage; }
    public String getDescription() { return description; }
    public boolean isRequiresPrescription() { return requiresPrescription; }
}
