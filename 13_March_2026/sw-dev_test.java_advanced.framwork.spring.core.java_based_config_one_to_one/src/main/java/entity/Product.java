package entity;

public class Product {

    private int productId;
    private String productName;
    private double price;

    public Product() {}

    public Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public String toString() {
        return "Product[id=" + productId + ", name=" + productName +
                ", price=" + price + "]";
    }
}