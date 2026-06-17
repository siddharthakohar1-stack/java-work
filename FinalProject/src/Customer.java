//Siddhartha Kohar - 116234
public class Customer {
    // Private instance variables (Encapsulation)
    private int customerId;
    private String customerName;
    private String email;
    private AccountStatus status;
    // Default Constructor
    public Customer() {
        this.customerId = 0;
        this.customerName = "Unknown";
        this.email = "Not Provided";
        this.status = AccountStatus.ACTIVE;
    }

    // Overloaded Constructor
    public Customer(int customerId, String customerName, String email, AccountStatus status) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.email = email;
        this.status = status;
    }

    // Getters
    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public AccountStatus getStatus() {
        return status;
    }

    // Setters
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    // Display method
    public void displayCustomer() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Email: " + email);
        System.out.println("Account Status: " + status);
    }

    // Main method for testing
    public static void main(String[] args) {

        // Using default constructor
        Customer customer1 = new Customer();

        // Using overloaded constructor
        Customer customer2 = new Customer(
                101,
                "Nitin Patel",
                "hydrapatel@example.com",
                AccountStatus.ACTIVE
        );

        System.out.println("Customer 1:");
        customer1.displayCustomer();

        System.out.println("\nCustomer 2:");
        customer2.displayCustomer();
    }
}
