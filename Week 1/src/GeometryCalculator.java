//Siddhartha Kohar
//ID= 116234
import java.util.Scanner;

public class GeometryCalculator {

    // Method for area of circle
    static double circle(double radius) {
        return 3.14 * radius * radius;
    }

    // Method for area of rectangle
    static double rectangle(double length, double breadth) {
        return length * breadth;
    }

    // Method for area of triangle
    static double triangle(double base, double height) {
        return 0.5 * base * height;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Circle input
        System.out.print("Enter radius of circle: ");
        double radius = input.nextDouble();

        // Rectangle input
        System.out.print("Enter length of rectangle: ");
        double length = input.nextDouble();

        System.out.print("Enter breadth of rectangle: ");
        double breadth = input.nextDouble();

        // Triangle input
        System.out.print("Enter base of triangle: ");
        double base = input.nextDouble();

        System.out.print("Enter height of triangle: ");
        double height = input.nextDouble();

        // Output
        System.out.println("\n----- Geometry Calculator -----");
        System.out.println("Circle Area: " + circle(radius));
        System.out.println("Rectangle Area: " + rectangle(length, breadth));
        System.out.println("Triangle Area: " + triangle(base, height));

        input.close();
    }
}
