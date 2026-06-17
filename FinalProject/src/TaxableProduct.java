//Siddhartha Kohar - 116234
// Abstract Superclass
abstract class TaxableProduct {
    protected int productId;
    protected String productName;
    protected double price;

    public TaxableProduct(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public abstract void displayDetails();
}
