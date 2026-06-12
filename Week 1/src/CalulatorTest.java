//Siddhartha Kohar
//ID= 116234

import java.util.Scanner;
public class CalulatorTest {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Asking for user values
        System.out.println("Enter the radius of circle: ");
        double radius = input.nextDouble();

        System.out.println("Enter the length of rectangle: ");
        double length = input.nextDouble();

        System.out.println("Enter the breadth of rectangle: ");
        double breadth = input.nextDouble();

        System.out.println("Enter the base of triangle: ");
        double base = input.nextDouble();

        System.out.println("Enter the height of triangle: ");
        double height = input.nextDouble();

        // Calling methods by using the class name
        double circle = GeometryCalculator.circle(radius);
        double rectangle = GeometryCalculator.rectangle(length, breadth);
        double triangle = GeometryCalculator.triangle(base, height);

        // Output
        System.out.println("\n---- Calculator Test ----");
        System.out.println("Area of Circle: " + circle);
        System.out.println("Area of Rectangle: " + rectangle);
        System.out.println("Area of Triangle: " + triangle);

        input.close();
    }
}