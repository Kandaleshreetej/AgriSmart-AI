package com.agrismartai.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String productName;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
    
    private String imageUrl;

    private String brand;

    private String model;

    private double price;

    private double rentalPricePerDay;

    private String productCondition;

    private int manufacturingYear;

    @Column(length = 2000)
    private String description;

    private String location;

    private boolean availableForSale;

    private boolean availableForRent;

    public Product() {
    }

    public Product(
            String productName,
            Category category,
            String brand,
            String model,
            double price,
            double rentalPricePerDay,
            String productCondition,
            int manufacturingYear,
            String description,
            String location,
            boolean availableForSale,
            boolean availableForRent
    ) {
        this.productName = productName;
        this.category = category;
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.rentalPricePerDay = rentalPricePerDay;
        this.productCondition = productCondition;
        this.manufacturingYear = manufacturingYear;
        this.description = description;
        this.location = location;
        this.availableForSale = availableForSale;
        this.availableForRent = availableForRent;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Category getCategory() {
        return category;
    }
    
    public String getImageUrl() {
        return imageUrl;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getRentalPricePerDay() {
        return rentalPricePerDay;
    }

    public void setRentalPricePerDay(double rentalPricePerDay) {
        this.rentalPricePerDay = rentalPricePerDay;
    }

    public String getProductCondition() {
        return productCondition;
    }

    public void setProductCondition(String productCondition) {
        this.productCondition = productCondition;
    }

    public int getManufacturingYear() {
        return manufacturingYear;
    }

    public void setManufacturingYear(int manufacturingYear) {
        this.manufacturingYear = manufacturingYear;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public boolean isAvailableForSale() {
        return availableForSale;
    }

    public void setAvailableForSale(boolean availableForSale) {
        this.availableForSale = availableForSale;
    }

    public boolean isAvailableForRent() {
        return availableForRent;
    }

    public void setAvailableForRent(boolean availableForRent) {
        this.availableForRent = availableForRent;
    }
}