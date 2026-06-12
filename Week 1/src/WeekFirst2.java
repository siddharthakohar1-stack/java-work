//Siddhartha kohar
//116234
import java.util.Scanner;
public class WeekFirst2 {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);
        // Read student name
        System.out.print("Enter Student Name: ");
        String studentName = input.nextLine();
        // Read roll number
        System.out.print("Enter Roll Number: ");
        String rollNumber = input.nextLine();
        // Read total marks
        System.out.print("Enter Total Marks: ");
        double totalMarks = input.nextDouble();

        // Display entered details
        System.out.println("\n--- Student Details ---");
        System.out.println("Student Name: " + studentName);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Total Marks: " + totalMarks);
        input.close();
    }
}