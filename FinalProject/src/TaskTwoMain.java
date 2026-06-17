//Siddhartha Kohar - 116234
// Main Class for Testing
public class TaskTwoMain {
    public static void main(String[] args) {

        PhysicalProduct laptop = new PhysicalProduct(
                101,
                "Laptop",
                1200.00,
                2.5,
                25.00
        );

        DigitalProduct ebook = new DigitalProduct(
                202,
                "Java Programming eBook",
                19.99,
                "https://download.example.com/java-ebook"
        );

        laptop.displayDetails();
        System.out.println();

        ebook.displayDetails();
    }
}
