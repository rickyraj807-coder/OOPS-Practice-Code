package Object;

class Product {
    private String name ;
    private int price;

    public Product(String name , int price) {
        this.name = name;
        this.price =price;
    }
    @Override
    public String toString() {
        return "Product: " + name + ", Price: " + price;
    }

    

}


public class Display {
    public static void main(String[] args) {
        String name = "Ricky";
        int price = 1000;
        Product p = new Product(name, price);
        System.out.println(p);

    }
}
