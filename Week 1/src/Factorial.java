import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get number from user

        System.out.print("Enter a positive number: ");

        int n = input.nextInt();

        int factorial = 1;

        int i = 1;

        // Calculate factorial using while loop

        while (i <= n) {

            factorial = factorial * i;

            i++;

        }

        // Print result

        System.out.println("Factorial = " + factorial);

        input.close();

    }

}
