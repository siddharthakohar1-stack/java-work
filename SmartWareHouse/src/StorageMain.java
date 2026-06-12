public class StorageMain {
    public static void main(String[] args) {
        // Instantiate a ColdBox object
        ColdBox myColdBox = new ColdBox(101, 500.50, 4);

        // Access properties and print initial details
        System.out.println("Storage Unit ID: " + myColdBox.id);
        System.out.println("Capacity: " + myColdBox.capacity + " kg");
        System.out.println("Initial Temperature: " + myColdBox.currentTemperature + "°C");
        System.out.println("----------------------------------------");

        // Call the interface method to adjust temperature
        myColdBox.adjustTemp(-5);
    }
}