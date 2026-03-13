package entity;

import java.io.Serializable;

public class Product implements Serializable {

    private Integer id;
    private String brand;
    private String name;
    private Double price;

    public Product() {
        this.id = 1;
        this.brand = "Apsara";
        this.name = "Pen";
        this.price = 29.99;
    }

    @Override
    public String toString() {
        return "Product[id=" + id + ", brand=" + brand + ", name=" + name + ", price=" + price + "]";
    }

}