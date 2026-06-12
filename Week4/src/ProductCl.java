public class ProductCl {
    private int productID;
    private String productName;
    private double price;

    // Constructor
    public Product(int productID, String productName, double price) {
        this.productID = productID;
        this.productName = productName;
        this.price = price;
    }

    // toString() method
    @Override
    public String toString() {
        return "Product ID: " + productID +
                ", Product Name: " + productName +
                ", Price: $" + price;
    }
}
