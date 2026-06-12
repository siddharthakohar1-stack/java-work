import java.util.Scanner;

public class Second {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get integer input from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check positive, negative, or zero
        if (number > 0) {
            System.out.println("Positive");
        }
        else if (number < 0) {
            System.out.println("Negative");
        }
        else {
            System.out.println("Zero");
        }

        input.close();
    }
}