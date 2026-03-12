package com.capgemini.software_development_testing.java_advanced.framework_spring.core.entity;

import java.io.Serializable;

public class Product implements Serializable {

    private Integer id;
    private String brand;
    private String name;
    private Double price;

    public Product() {}

    public Product(Integer id, String brand, String name, Double price) {
        this.id = id;
        this.brand = brand;
        this.name = name;
        this.price = price;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    @Override
    public String toString() {
        return "Product [id=" + id + ", brand=" + brand +
                ", name=" + name + ", price=" + price + "]";
    }
}