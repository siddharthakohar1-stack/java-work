//Siddhartha Kohar - 116234
// Subclass: PhysicalProduct
class PhysicalProduct extends Product {

    private double shippingWeight;
    private double shippingCost;

    public PhysicalProduct(int productId, String productName, double price,
                           double shippingWeight, double shippingCost) {
        super(productId, productName, price);
        this.shippingWeight = shippingWeight;
        this.shippingCost = shippingCost;
    }

    @Override
    public void displayDetails() {
        System.out.println("=== Physical Product ===");
        System.out.println("ID: " + productId);
        System.out.println("Name: " + productName);
        System.out.println("Price: $" + price);
        System.out.println("Shipping Weight: " + shippingWeight + " kg");
        System.out.println("Shipping Cost: $" + shippingCost);
    }
}
