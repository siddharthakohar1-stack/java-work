//Siddhartha Kohar - 116234
//Abstract Superclass
abstract class Product {

    // Common properties
    protected int productId;
    protected String productName;
    protected double price;

    // Constructor
    public Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    // Abstract method
    public abstract void displayDetails();
}