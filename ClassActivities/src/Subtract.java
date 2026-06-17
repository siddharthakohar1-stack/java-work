import java.util.Scanner;
public class Subtract{
    // Step 2: Create a main() method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Use a lambda expression to implement the subtract() method
        Subtraction s = (x, y) -> {
            // The method should print the value of x - y
            System.out.println("Result: " + (x - y));
        };

        // Take two int input from the user
        System.out.print("Enter first number (num1): ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second number (num2): ");
        int num2 = scanner.nextInt();

        // Call the subtract() method and pass num1, num2
        s.Subtract(num1, num2);

        scanner.close();
    }
}