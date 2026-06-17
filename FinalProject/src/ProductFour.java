// Abstract Superclass
abstract class ProductFour implements Taxable {
    protected int productId;
    protected String productName;
    protected double price;

    public ProductFour (int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public abstract void displayDetails();
}
