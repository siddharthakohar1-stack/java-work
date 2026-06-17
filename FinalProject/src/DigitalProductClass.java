//Siddhartha Kohar - 116234
// DigitalProductClass
class DigitalProductClass extends Product implements Taxable {

    private String downloadLink;

    public DigitalProductClass(int productId, String productName, double price,
                          String downloadLink) {
        super(productId, productName, price);
        this.downloadLink = downloadLink;
    }

    @Override
    public double calculateTax() {
        return price * 0.02; // 2% digital goods tax
    }

    @Override
    public void displayDetails() {
        System.out.println("=== Digital Product ===");
        System.out.println("ID: " + productId);
        System.out.println("Name: " + productName);
        System.out.println("Price: $" + price);
        System.out.println("Download Link: " + downloadLink);
        System.out.println("Tax: $" + calculateTax());
    }
}

