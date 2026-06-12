import java.util.Scanner;
public class FactorialLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Get input from user
        System.out.print("Enter a positive number: ");
        int n = input.nextInt();
        int sum = 0;
        // Add numbers from 1 to n
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        // Print result
        System.out.println("Sum = " + sum);

        input.close();
    }
}
