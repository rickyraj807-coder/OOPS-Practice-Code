
package Encapsulation;

class Product {

    // Private variables
    private int productId;
    private String productName;
    private int price;

    // Constructor
    Product(int productId, String productName, int price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    // Getter methods
    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public int getPrice() {
        return price;
    }

    // Setter method
    public void setPrice(int price) {
        this.price = price;
    }
}

public class product_Management {

    public static void main(String[] args) {

        // Creating object and initializing values
        Product p = new Product(101, "Laptop", 50000);

        // Printing old price
        System.out.println("Old Price: " + p.getPrice());

        // Updating price
        p.setPrice(60000);

        // Printing updated price
        System.out.println("Updated Price: " + p.getPrice());
    }
}
