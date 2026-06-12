import java.util.ArrayList;

public class InventoryManager {
    private ArrayList<Product> inventoryList;

    // Constructor
    public InventoryManager() {
        inventoryList = new ArrayList<>();
    }

    // Add product
    public void addProduct(Product p) {
        inventoryList.add(p);
    }

    // Remove product by ID
    public void removeProduct(int productID) {
        for (int i = 0; i < inventoryList.size(); i++) {
            if (inventoryList.get(i).getProductID() == productID) {
                inventoryList.remove(i);
                System.out.println("Product removed successfully.");
                return;
            }
        }
        System.out.println("Product not found.");
    }

    // Display inventory and calculate total value
    public void displayInventory() {
        double totalValue = 0;

        System.out.println("Inventory List:");
        for (Product p : inventoryList) {
            System.out.println(p);
            totalValue += p.getPrice();
        }

        System.out.println("Total Inventory Value: $" + totalValue);
    }
}