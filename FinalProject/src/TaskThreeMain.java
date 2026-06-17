//Siddhartha Kohar - 116234
// Main Class
public class TaskThreeMain{
    public static void main(String[] args) {

        // Polymorphism using Taxable interface
        Taxable product1 = new PhysicalProductClass(
                101,
                "Laptop",
                1000.00,
                2.5,
                25.00
        );

        Taxable product2 = new DigitalProductClass(
                202,
                "Java eBook",
                50.00,
                "https://download.example.com/java-ebook"
        );

        System.out.println("Physical Product Tax: $" + product1.calculateTax());
        System.out.println("Digital Product Tax: $" + product2.calculateTax());
    }
}
