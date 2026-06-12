//Siddhartha Kohar
//116234

import java.util.Scanner;

public class WeekFirst {
    public static void main(String[] args) {

        // Constant variable for base tuition
        final double baseTuition = 1536.00;

        // Scanner object
        Scanner input = new Scanner(System.in);

        // Taking user input
        System.out.print("Enter Student Name: ");
        String studentName = input.nextLine();

        System.out.print("Enter Student ID: ");
        String studentID = input.nextLine();

        // Calculate 10% discount
        double discount = baseTuition * 0.10;

        // Final amount after discount
        double finalAmount = baseTuition - discount;

        // Display receipt
        System.out.println("\n===== IAU Registrar Billing Receipt =====");
        System.out.println("Student Name   : " + studentName);
        System.out.println("Student ID     : " + studentID);
        System.out.println("Original Price : $" + baseTuition);
        System.out.println("Discount (10%) : $" + discount);
        System.out.println("Final Total    : $" + finalAmount);
        System.out.println("=========================================");

        input.close();
    }
}
