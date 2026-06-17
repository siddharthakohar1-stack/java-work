//Siddhartha Kohar - 116234
// PhysicalProduct Class
class PhysicalProductClass extends Product implements Taxable {

    private double shippingWeight;
    private double shippingCost;

    public PhysicalProductClass(int productId, String productName, double price,
                           double shippingWeight, double shippingCost) {
        super(productId, productName, price);
        this.shippingWeight = shippingWeight;
        this.shippingCost = shippingCost;
    }

    @Override
    public double calculateTax() {
        return price * 0.07; // 7% sales tax
    }

    @Override
    public void displayDetails() {
        System.out.println("=== Physical Product ===");
        System.out.println("ID: " + productId);
        System.out.println("Name: " + productName);
        System.out.println("Price: $" + price);
        System.out.println("Shipping Weight: " + shippingWeight + " kg");
        System.out.println("Shipping Cost: $" + shippingCost);
        System.out.println("Tax: $" + calculateTax());
    }
}

