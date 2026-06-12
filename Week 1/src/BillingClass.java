// Siddhartha Kohar
//116234

import java.util.Scanner;

public class BillingClass {
    static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Ask user for units consumed
        System.out.println("Enter the number of units:");
        int numOfUnits = input.nextInt();

        double rate = 0.0;

        // Determine rate per unit
        if (numOfUnits <= 100) {
            rate = 1.0;
        } else {
            rate = 2.0;
        }

        // Calculate total bill with 20% surcharge
        double payableAmount = ((double) numOfUnits * rate) * 1.20;

        // Display final bill
        System.out.println("Total Bill: Rs. " + payableAmount);

        input.close();
    }
}