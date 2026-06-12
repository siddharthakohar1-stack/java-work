import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Assign an array to the numbers variable
        int[] numbers = {10, 20, 30};

        Scanner scanner = new Scanner(System.in);

        try {
            // 2. Take an integer input and assign it to the index variable
            System.out.print("Enter an index: ");
            int index = scanner.nextInt();

            // 3. Print the element at that given index
            System.out.println(numbers[index]);

        } // 4. Use exception handling to catch an out-of-bounds index
        catch (ArrayIndexOutOfBoundsException e) {
            // Print the requested custom message
            System.out.println("Index is wrong");
        } finally {
            scanner.close();
        }
    }
}

void main() {
}