package entity;

import java.io.Serializable;

import org.springframework.stereotype.Component;

@Component
public class Product implements Serializable {

    private Integer id = 1;
    private String brand = "Apsara";
    private String name = "Pen";
    private Double price = 29.99;

    public Product() {
    }

    public Product(Integer id, String brand, String name, Double price) {
        this.id = id;
        this.brand = brand;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product[id=" + id + ", brand=" + brand + ", name=" + name + ", price=" + price + "]";
    }
}