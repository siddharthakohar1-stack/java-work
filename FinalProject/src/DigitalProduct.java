//Siddhartha Kohar - 116234
// Subclass: DigitalProduct
class DigitalProduct extends Product {

    private String downloadLink;

    public DigitalProduct(int productId, String productName, double price,
                          String downloadLink) {
        super(productId, productName, price);
        this.downloadLink = downloadLink;
    }

    @Override
    public void displayDetails() {
        System.out.println("=== Digital Product ===");
        System.out.println("ID: " + productId);
        System.out.println("Name: " + productName);
        System.out.println("Price: $" + price);
        System.out.println("Download Link: " + downloadLink);
    }
}

